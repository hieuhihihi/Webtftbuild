/**
 * TFT TEAM BUILDER - MUSIC SET
 * Kết nối Spring Boot Backend + Frontend ĐTCL
 */

const API_BASE = 'http://localhost:8080/api';

// Helper: Fix asset URLs for both file:/// and http:// hosting with auto cache-busting
const ASSET_VERSION = 'v=20261206_champs_v5';
function fixAssetUrl(url) {
  if (!url) return '';
  let cleanUrl = url;
  if (!url.startsWith('http://') && !url.startsWith('https://') && !url.startsWith('data:')) {
    cleanUrl = url.replace(/^\/+/, '');
  }
  if (!cleanUrl.includes('?')) {
    cleanUrl += '?' + ASSET_VERSION;
  }
  return cleanUrl;
}

// State
let allChampions = [];
let allTraits = [];
let allItems = [];

// Board grid: 4 rows (Y: 0..3) x 7 columns (X: 0..6)
// Key: `${x}_${y}` => Unit object or null
const boardUnits = {};
let selectedUnit = null; // Currently selected unit { x, y }
let currentCompId = null;

// Initialize
document.addEventListener('DOMContentLoaded', async () => {
  initHexBoard();
  setupEventListeners();
  await loadGameData();
});

/* =========================================================================
   1. KHỞI TẠO BÀN CỜ HEXAGONAL (4 HÀNG x 7 CỘT)
   ========================================================================= */
function initHexBoard() {
  const boardEl = document.getElementById('tft-hex-board');
  boardEl.innerHTML = '';

  for (let y = 0; y < 4; y++) {
    const rowEl = document.createElement('div');
    rowEl.className = 'hex-row';
    rowEl.dataset.row = y;

    for (let x = 0; x < 7; x++) {
      const cellEl = document.createElement('div');
      cellEl.className = 'hex-cell';
      cellEl.dataset.x = x;
      cellEl.dataset.y = y;

      const innerEl = document.createElement('div');
      innerEl.className = 'hex-inner';
      innerEl.innerHTML = `<span class="hex-coord">${y},${x}</span>`;

      cellEl.appendChild(innerEl);

      // Drag & Drop events on hex cell
      cellEl.addEventListener('dragover', handleHexDragOver);
      cellEl.addEventListener('dragleave', handleHexDragLeave);
      cellEl.addEventListener('drop', handleHexDrop);

      // Click to select
      cellEl.addEventListener('click', () => handleHexClick(x, y));

      rowEl.appendChild(cellEl);
    }

    boardEl.appendChild(rowEl);
  }
}

/* =========================================================================
   2. TẢI DỮ LIỆU TỪ BACKEND HOẶC FILE JSON
   ========================================================================= */
async function loadGameData() {
  showToast('Đang kết nối backend...', 'info');

  try {
    // 1. Fetch Champions
    const champRes = await fetch(`${API_BASE}/game-data/champions`).catch(() => null);
    if (champRes && champRes.ok) {
      allChampions = await champRes.json();
    } else {
      // Fallback local JSON with cache-buster
      const fallback = await fetch('champions.json?' + ASSET_VERSION);
      allChampions = await fallback.json();
    }

    // 2. Fetch Traits (Ưu tiên nạp dữ liệu chi tiết từ traits.json với đầy đủ chỉ số và các mốc)
    let richTraits = [];
    try {
      const fallback = await fetch('traits.json?' + ASSET_VERSION);
      richTraits = await fallback.json();
    } catch (e) {
      console.warn('Không thể nạp traits.json:', e);
    }

    const traitRes = await fetch(`${API_BASE}/game-data/traits`).catch(() => null);
    if (traitRes && traitRes.ok) {
      const backendTraits = await traitRes.json();
      const richMap = new Map();
      richTraits.forEach(t => {
        if (t.name) richMap.set(t.name.toLowerCase(), t);
        if (t.englishName) richMap.set(t.englishName.toLowerCase(), t);
      });

      allTraits = backendTraits.map(bt => {
        const rich = richMap.get((bt.name || '').toLowerCase());
        return {
          ...bt,
          englishName: (rich && rich.englishName) || bt.englishName || '',
          icon: (rich && rich.icon) || '🎶',
          description: (rich && rich.description) || bt.description || '',
          tiers: (rich && rich.tiers) || []
        };
      });

      // Bổ sung các tộc/hệ có trong traits.json nhưng chưa có trong backend
      richTraits.forEach(rt => {
        if (!allTraits.some(t => t.name.toLowerCase() === rt.name.toLowerCase())) {
          allTraits.push(rt);
        }
      });
    } else {
      allTraits = richTraits;
    }

    // 3. Fetch Items
    const itemRes = await fetch(`${API_BASE}/game-data/items`).catch(() => null);
    if (itemRes && itemRes.ok) {
      allItems = await itemRes.json();
    } else {
      const fallback = await fetch('items.json');
      allItems = await fallback.json();
    }

    showToast(`Đã nạp ${allChampions.length} tướng, ${allTraits.length} tộc/hệ và ${allItems.length} trang bị!`, 'success');
  } catch (err) {
    console.error('Lỗi khi nạp dữ liệu:', err);
    showToast('Lỗi khi tải dữ liệu từ backend.', 'error');
  }

  // Render components
  renderTraitFilterDropdown();
  renderChampionPool(allChampions);
  renderItemInventory(allItems);
  renderTraitSidebar();
  loadPendingCompFromHome();
}

/* =========================================================================
   3. KHO TƯỚNG & BỘ LỌC
   ========================================================================= */
function renderTraitFilterDropdown() {
  const select = document.getElementById('trait-filter-select');
  select.innerHTML = '<option value="all">Tất cả Tộc/Hệ</option>';

  // Sort traits alphabetically
  const sorted = [...allTraits].sort((a, b) => a.name.localeCompare(b.name));
  sorted.forEach(t => {
    const opt = document.createElement('option');
    opt.value = t.name;
    opt.textContent = t.name;
    select.appendChild(opt);
  });
}

function renderChampionPool(champions) {
  const poolEl = document.getElementById('champion-pool-grid');
  poolEl.innerHTML = '';
  document.getElementById('pool-count-label').textContent = `${champions.length} tướng`;

  champions.forEach(champ => {
    const card = document.createElement('div');
    card.className = `champ-card cost-card-${champ.cost}`;
    card.draggable = true;
    card.dataset.champId = champ.id;

    // Trait tags list
    const traitsList = (champ.traits || []).map(t => typeof t === 'string' ? t : t.name);
    const traitPillsHtml = traitsList.map(t => `<span class="champ-trait-pill" data-trait="${t}">${t}</span>`).join('');

    const avatarSrc = fixAssetUrl(champ.avatarUrl || champ.cardUrl);

    card.innerHTML = `
      <div class="champ-card-image">
        <img src="${avatarSrc}" alt="${champ.name}">
        <div class="champ-cost-pill">${champ.cost} 🪙</div>
      </div>
      <div class="champ-card-info">
        <div class="champ-card-name" title="${champ.name}">${champ.name}</div>
        <div class="champ-card-traits">${traitPillsHtml}</div>
      </div>
    `;

    // Drag start
    card.addEventListener('dragstart', (e) => {
      e.dataTransfer.setData('text/plain', JSON.stringify({
        type: 'champion_new',
        championId: champ.id
      }));
      e.dataTransfer.effectAllowed = 'copy';
    });

    // Click to add to first empty cell (bỏ qua nếu click trúng badge tộc hệ)
    card.addEventListener('click', (e) => {
      if (e.target.closest('.champ-trait-pill')) return;
      addChampionToFirstEmptySlot(champ);
    });

    poolEl.appendChild(card);
  });
}

function filterChampions() {
  const query = document.getElementById('champion-search').value.toLowerCase().trim();
  const activeCostBtn = document.querySelector('.cost-btn.active');
  const selectedCost = activeCostBtn ? activeCostBtn.dataset.cost : 'all';
  const selectedTrait = document.getElementById('trait-filter-select').value;

  const filtered = allChampions.filter(c => {
    // 1. Cost filter
    if (selectedCost !== 'all' && c.cost.toString() !== selectedCost) return false;

    // 2. Trait filter
    if (selectedTrait !== 'all') {
      const cTraits = (c.traits || []).map(t => typeof t === 'string' ? t : t.name);
      if (!cTraits.includes(selectedTrait)) return false;
    }

    // 3. Search query
    if (query) {
      const matchName = c.name.toLowerCase().includes(query);
      const cTraits = (c.traits || []).map(t => typeof t === 'string' ? t : t.name);
      const matchTrait = cTraits.some(t => t.toLowerCase().includes(query));
      if (!matchName && !matchTrait) return false;
    }

    return true;
  });

  renderChampionPool(filtered);
}

/* =========================================================================
   4. KHO TRANG BỊ & LẮP ĐỒ
   ========================================================================= */
function renderItemInventory(items) {
  const grid = document.getElementById('items-grid');
  grid.innerHTML = '';
  document.getElementById('item-count-label').textContent = `${items.length} món`;

  items.forEach(item => {
    const card = document.createElement('div');
    card.className = 'item-card';
    card.draggable = true;
    card.dataset.itemId = item.id;
    card.title = `${item.name}\n${item.description || ''}`;

    const iconSrc = fixAssetUrl(item.iconUrl);
    card.innerHTML = `<img src="${iconSrc}" alt="${item.name}">`;

    // Drag item
    card.addEventListener('dragstart', (e) => {
      e.dataTransfer.setData('text/plain', JSON.stringify({
        type: 'item_equip',
        itemId: item.id
      }));
      e.dataTransfer.effectAllowed = 'copy';
    });

    // Click to equip to selected champion
    card.addEventListener('click', () => {
      if (selectedUnit) {
        equipItemToUnit(selectedUnit.x, selectedUnit.y, item);
      } else {
        showToast('Hãy click chọn 1 tướng trên bàn cờ trước khi chọn trang bị!', 'info');
      }
    });

    grid.appendChild(card);
  });
}

function equipItemToUnit(x, y, item) {
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  if (!unit) return;

  if (!unit.items) unit.items = [];
  if (unit.items.length >= 3) {
    showToast(`${unit.champion.name} đã đủ tối đa 3 trang bị!`, 'error');
    return;
  }

  unit.items.push(item);
  renderBoard();
  renderUnitDetails(unit);
  showToast(`Đã trang bị ${item.name} cho ${unit.champion.name}!`, 'success');
}

function unequipItemFromUnit(x, y, itemIndex) {
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  if (!unit || !unit.items) return;

  const removed = unit.items.splice(itemIndex, 1)[0];
  renderBoard();
  renderUnitDetails(unit);
  showToast(`Đã gỡ ${removed.name} khỏi ${unit.champion.name}!`, 'info');
}

/* =========================================================================
   5. THAO TÁC TRÊN BÀN CỜ (THÊM, XOÁ, NÂNG SAO, DI CHUYỂN, ĐỔI CHỖ)
   ========================================================================= */
function addChampionToFirstEmptySlot(champ) {
  // Find first empty cell
  for (let y = 0; y < 4; y++) {
    for (let x = 0; x < 7; x++) {
      const key = `${x}_${y}`;
      if (!boardUnits[key]) {
        setUnitAt(x, y, {
          champion: champ,
          positionX: x,
          positionY: y,
          starLevel: 1,
          isCarry: false,
          items: []
        });
        selectUnit(x, y);
        showToast(`Đã thêm ${champ.name} vào ô (${y}, ${x})`, 'success');
        return;
      }
    }
  }
  showToast('Bàn cờ đã đầy (tối đa 28 ô)!', 'error');
}

function setUnitAt(x, y, unit) {
  const key = `${x}_${y}`;
  if (unit) {
    unit.positionX = x;
    unit.positionY = y;
    boardUnits[key] = unit;
  } else {
    delete boardUnits[key];
  }
  renderBoard();
  updateBoardStats();
  renderTraitSidebar();
}

function removeUnitAt(x, y) {
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  if (unit) {
    const name = unit.champion.name;
    delete boardUnits[key];
    if (selectedUnit && selectedUnit.x === x && selectedUnit.y === y) {
      selectedUnit = null;
      renderUnitDetails(null);
    }
    renderBoard();
    updateBoardStats();
    renderTraitSidebar();
    showToast(`Đã xoá ${name} khỏi bàn cờ!`, 'info');
  }
}

function setStarLevel(x, y, star) {
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  if (!unit) return;

  unit.starLevel = star;
  renderBoard();
  renderUnitDetails(unit);
  showToast(`Đã nâng cấp ${unit.champion.name} lên ${star} ★!`, 'success');
}

function toggleCarry(x, y) {
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  if (!unit) return;

  unit.isCarry = !unit.isCarry;
  renderBoard();
  renderUnitDetails(unit);
  showToast(`${unit.champion.name} ${unit.isCarry ? 'được đặt làm CHỦ LỰC 👑' : 'đã huỷ chủ lực'}!`, 'info');
}

/* =========================================================================
   6. RENDER BÀN CỜ & Ô CỜ
   ========================================================================= */
function renderBoard() {
  for (let y = 0; y < 4; y++) {
    for (let x = 0; x < 7; x++) {
      const cellEl = document.querySelector(`.hex-cell[data-x="${x}"][data-y="${y}"]`);
      if (!cellEl) continue;

      const innerEl = cellEl.querySelector('.hex-inner');
      const key = `${x}_${y}`;
      const unit = boardUnits[key];

      // Reset classes
      cellEl.className = 'hex-cell';
      if (selectedUnit && selectedUnit.x === x && selectedUnit.y === y) {
        cellEl.classList.add('selected');
      }

      if (unit) {
        cellEl.classList.add('occupied', `cost-border-${unit.champion.cost}`);
        cellEl.draggable = true;

        // Stars string
        const starsStr = unit.starLevel === 3 ? '★★★' : (unit.starLevel === 2 ? '★★' : '★');
        const starClass = `star-${unit.starLevel || 1}`;

        // Carry crown
        const carryHtml = unit.isCarry ? '<span class="hex-carry-crown" title="Chủ lực">👑</span>' : '';

        // Items HTML
        let itemsHtml = '';
        if (unit.items && unit.items.length > 0) {
          itemsHtml = '<div class="hex-items-row">' +
            unit.items.map(it => `<div class="hex-item-badge" title="${it.name}"><img src="${fixAssetUrl(it.iconUrl)}"></div>`).join('') +
            '</div>';
        }

        const champAvatar = fixAssetUrl(unit.champion.avatarUrl || unit.champion.cardUrl);

        innerEl.innerHTML = `
          <div class="hex-champion">
            <img class="hex-avatar" src="${champAvatar}" alt="${unit.champion.name}">
            <span class="hex-stars ${starClass}">${starsStr}</span>
            ${carryHtml}
            <span class="hex-champ-name">${unit.champion.name}</span>
            ${itemsHtml}
          </div>
        `;

        // Board unit dragstart
        cellEl.ondragstart = (e) => {
          e.dataTransfer.setData('text/plain', JSON.stringify({
            type: 'champion_move',
            fromX: x,
            fromY: y
          }));
          e.dataTransfer.effectAllowed = 'move';
        };
      } else {
        cellEl.draggable = false;
        cellEl.ondragstart = null;
        innerEl.innerHTML = `<span class="hex-coord">${y},${x}</span>`;
      }
    }
  }
}

function updateBoardStats() {
  const units = Object.values(boardUnits);
  const count = units.length;
  document.getElementById('unit-count').textContent = `${count} / 10`;

  // Calculate level recommendation
  const level = Math.max(1, Math.min(10, count || 1));
  document.getElementById('current-level').textContent = level;
}

/* =========================================================================
   7. DRAG & DROP LOGIC TRÊN BÀN CỜ
   ========================================================================= */
function handleHexDragOver(e) {
  e.preventDefault();
  e.currentTarget.classList.add('drag-over');
}

function handleHexDragLeave(e) {
  e.currentTarget.classList.remove('drag-over');
}

function handleHexDrop(e) {
  e.preventDefault();
  const cellEl = e.currentTarget;
  cellEl.classList.remove('drag-over');

  const toX = parseInt(cellEl.dataset.x, 10);
  const toY = parseInt(cellEl.dataset.y, 10);

  const rawData = e.dataTransfer.getData('text/plain');
  if (!rawData) return;

  try {
    const data = JSON.parse(rawData);

    // Case 1: Thêm tướng mới từ kho
    if (data.type === 'champion_new') {
      const champ = allChampions.find(c => c.id === data.championId);
      if (champ) {
        setUnitAt(toX, toY, {
          champion: champ,
          positionX: toX,
          positionY: toY,
          starLevel: 1,
          isCarry: false,
          items: []
        });
        selectUnit(toX, toY);
        showToast(`Đã đặt ${champ.name} vào ô (${toY}, ${toX})`, 'success');
      }
    }

    // Case 2: Di chuyển hoặc hoán đổi vị trí tướng trên bàn cờ
    else if (data.type === 'champion_move') {
      const fromX = data.fromX;
      const fromY = data.fromY;
      if (fromX === toX && fromY === toY) return;

      const fromKey = `${fromX}_${fromY}`;
      const toKey = `${toX}_${toY}`;

      const unitA = boardUnits[fromKey];
      const unitB = boardUnits[toKey];

      // Swap or move
      boardUnits[toKey] = unitA;
      if (unitA) {
        unitA.positionX = toX;
        unitA.positionY = toY;
      }

      if (unitB) {
        boardUnits[fromKey] = unitB;
        unitB.positionX = fromX;
        unitB.positionY = fromY;
      } else {
        delete boardUnits[fromKey];
      }

      selectUnit(toX, toY);
      renderBoard();
      updateBoardStats();
      renderTraitSidebar();
    }

    // Case 3: Kéo trang bị trực tiếp thả vào tướng trên ô cờ
    else if (data.type === 'item_equip') {
      const item = allItems.find(i => i.id === data.itemId);
      if (item) {
        if (boardUnits[`${toX}_${toY}`]) {
          equipItemToUnit(toX, toY, item);
          selectUnit(toX, toY);
        } else {
          showToast('Hãy thả trang bị vào ô có tướng!', 'error');
        }
      }
    }
  } catch (err) {
    console.error('Lỗi khi drop:', err);
  }
}

/* =========================================================================
   8. CHI TIẾT TƯỚNG ĐANG CHỌN (RIGHT PANEL)
   ========================================================================= */
function handleHexClick(x, y) {
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  if (unit) {
    selectUnit(x, y);
  } else {
    // If an occupied unit was already selected, move it to this clicked empty slot!
    if (selectedUnit) {
      const fromKey = `${selectedUnit.x}_${selectedUnit.y}`;
      const fromUnit = boardUnits[fromKey];
      if (fromUnit) {
        delete boardUnits[fromKey];
        fromUnit.positionX = x;
        fromUnit.positionY = y;
        boardUnits[key] = fromUnit;
        selectUnit(x, y);
        renderBoard();
        return;
      }
    }
    selectedUnit = null;
    renderBoard();
    renderUnitDetails(null);
  }
}

function selectUnit(x, y) {
  selectedUnit = { x, y };
  const key = `${x}_${y}`;
  const unit = boardUnits[key];
  renderBoard();
  renderUnitDetails(unit);
}

function renderUnitDetails(unit) {
  const panel = document.getElementById('selected-unit-content');
  if (!unit) {
    panel.innerHTML = '<p class="selected-unit-placeholder">👉 Click vào 1 tướng trên bàn cờ để chỉnh cấp sao, gán chủ lực và lắp đồ.</p>';
    return;
  }

  const champ = unit.champion;
  const traits = (champ.traits || []).map(t => typeof t === 'string' ? t : t.name);

  // Equipped items slots (3 slots)
  const items = unit.items || [];
  let slotsHtml = '';
  for (let i = 0; i < 3; i++) {
    if (items[i]) {
      slotsHtml += `
        <div class="item-slot filled" title="${items[i].name} (Click để gỡ)" onclick="unequipItemFromUnit(${unit.positionX}, ${unit.positionY}, ${i})">
          <img src="${fixAssetUrl(items[i].iconUrl)}" alt="${items[i].name}">
          <span class="remove-item-badge">&times;</span>
        </div>
      `;
    } else {
      slotsHtml += `
        <div class="item-slot" title="Kéo hoặc chọn đồ từ kho bên dưới">
          <span style="font-size: 16px; color: var(--text-dim);">+</span>
        </div>
      `;
    }
  }

  const detailAvatar = fixAssetUrl(champ.avatarUrl || champ.cardUrl);

  panel.innerHTML = `
    <div class="unit-card-active">
      <div class="unit-card-top">
        <div class="unit-card-avatar" style="border-color: var(--cost-${champ.cost});">
          <img src="${detailAvatar}" alt="${champ.name}">
        </div>
        <div class="unit-card-info">
          <h4>${champ.name}</h4>
          <span class="unit-card-cost" style="color: var(--cost-${champ.cost});">${champ.cost} Vàng</span>
          <div class="unit-card-traits">
            ${traits.map(t => `<span class="trait-tag" data-trait="${t}">${t}</span>`).join('')}
          </div>
        </div>
      </div>

      <!-- Star Upgrade Actions -->
      <div class="unit-actions-row">
        <button class="star-btn ${unit.starLevel === 1 ? 'active' : ''}" onclick="setStarLevel(${unit.positionX}, ${unit.positionY}, 1)">
          ★ 1 Sao
        </button>
        <button class="star-btn ${unit.starLevel === 2 ? 'active' : ''}" onclick="setStarLevel(${unit.positionX}, ${unit.positionY}, 2)">
          ★★ 2 Sao
        </button>
        <button class="star-btn ${unit.starLevel === 3 ? 'active' : ''}" onclick="setStarLevel(${unit.positionX}, ${unit.positionY}, 3)">
          ★★★ 3 Sao
        </button>
      </div>

      <!-- Carry Toggle -->
      <button class="carry-btn ${unit.isCarry ? 'active' : ''}" onclick="toggleCarry(${unit.positionX}, ${unit.positionY})">
        👑 ${unit.isCarry ? 'Chủ Lực Đội Hình' : 'Gán Làm Chủ Lực'}
      </button>

      <!-- Equipped Items -->
      <div class="equipped-items-section">
        <div class="equipped-label">Trang bị (${items.length}/3) - Click để gỡ</div>
        <div class="equipped-slots">
          ${slotsHtml}
        </div>
      </div>

      <!-- Delete Button -->
      <button class="unit-remove-btn" onclick="removeUnitAt(${unit.positionX}, ${unit.positionY})">
        🗑️ Xoá Tướng Khỏi Bàn Cờ
      </button>
    </div>
  `;
}

/* =========================================================================
   9. TÍNH TOÁN VÀ HIỂN THỊ TỘC / HỆ
   ========================================================================= */
function renderTraitSidebar() {
  const container = document.getElementById('traits-list');
  const countLabel = document.getElementById('active-trait-count');

  // Count distinct champions on board
  const placedUnits = Object.values(boardUnits);
  if (placedUnits.length === 0) {
    container.innerHTML = '<div class="empty-traits">Kéo hoặc thêm tướng lên bàn cờ để kích hoạt Tộc/Hệ</div>';
    countLabel.textContent = '0 kích hoạt';
    return;
  }

  // Count distinct champions by name
  const distinctChamps = new Map();
  placedUnits.forEach(u => {
    if (!distinctChamps.has(u.champion.name)) {
      distinctChamps.set(u.champion.name, u.champion);
    }
  });

  // Count traits
  const traitCounts = {};
  distinctChamps.forEach(champ => {
    (champ.traits || []).forEach(tr => {
      const name = typeof tr === 'string' ? tr : tr.name;
      traitCounts[name] = (traitCounts[name] || 0) + 1;
    });
  });

  // Calculate active tiers
  let activeCount = 0;
  const traitRows = [];

  Object.keys(traitCounts).forEach(traitName => {
    const count = traitCounts[traitName];
    const traitMeta = findTraitMeta(traitName);
    const breakpointsStr = traitMeta ? traitMeta.breakpoints : '2,4,6';
    const bps = breakpointsStr.split(',').map(s => parseInt(s.trim(), 10)).filter(n => !isNaN(n));

    // Determine tier
    let tier = 'none';
    let activeBp = 0;
    for (let i = 0; i < bps.length; i++) {
      if (count >= bps[i]) {
        activeBp = bps[i];
        if (bps.length === 1) tier = 'gold';
        else if (i === 0) tier = 'bronze';
        else if (i === 1) tier = 'silver';
        else if (i === 2) tier = 'gold';
        else tier = 'prismatic';
      }
    }

    if (tier !== 'none') activeCount++;

    traitRows.push({
      name: traitName,
      displayName: traitMeta ? traitMeta.name : traitName,
      icon: (traitMeta && traitMeta.icon) ? traitMeta.icon : '🎶',
      count,
      breakpoints: bps,
      tier,
      activeBp
    });
  });

  // Sort: active traits first (descending tier and count), then inactive
  const tierWeight = { prismatic: 4, gold: 3, silver: 2, bronze: 1, none: 0 };
  traitRows.sort((a, b) => {
    const diffTier = tierWeight[b.tier] - tierWeight[a.tier];
    if (diffTier !== 0) return diffTier;
    return b.count - a.count;
  });

  countLabel.textContent = `${activeCount} kích hoạt`;

  container.innerHTML = traitRows.map(tr => {
    const bpDisplay = tr.breakpoints.join(' > ');
    return `
      <div class="trait-item ${tr.tier !== 'none' ? 'tier-active tier-' + tr.tier : ''}" data-trait="${tr.name}">
        <div class="trait-left">
          <div class="trait-icon-box">${tr.icon}</div>
          <span class="trait-name">${tr.displayName}</span>
        </div>
        <div class="trait-right">
          <span class="trait-count">${tr.count}</span>
          <span class="trait-breakpoints">(${bpDisplay})</span>
        </div>
      </div>
    `;
  }).join('');
}

/* =========================================================================
   TRAIT TOOLTIP COMPONENT (Hiển thị chỉ số & các mốc Tộc / Hệ khi lia chuột)
   ========================================================================= */
let activeTooltipTrait = null;

function findTraitMeta(traitName) {
  if (!traitName) return null;
  const clean = traitName.trim().toLowerCase();
  return allTraits.find(t => 
    (t.name && t.name.toLowerCase() === clean) || 
    (t.englishName && t.englishName.toLowerCase() === clean)
  ) || null;
}

function getTraitBoardCount(traitName) {
  const meta = findTraitMeta(traitName);
  const targetNames = new Set([traitName.toLowerCase()]);
  if (meta) {
    if (meta.name) targetNames.add(meta.name.toLowerCase());
    if (meta.englishName) targetNames.add(meta.englishName.toLowerCase());
  }

  // Đếm số lượng tướng khác nhau trên bàn cờ
  const placedChamps = new Set();
  Object.values(boardUnits).forEach(unit => {
    if (!unit || !unit.champion) return;
    const cName = unit.champion.name;
    if (placedChamps.has(cName)) return;

    const champTraits = (unit.champion.traits || []).map(t => 
      (typeof t === 'string' ? t : t.name).toLowerCase()
    );

    const matches = champTraits.some(ct => targetNames.has(ct));
    if (matches) {
      placedChamps.add(cName);
    }
  });

  return placedChamps.size;
}

function getChampionsForTrait(traitName) {
  const meta = findTraitMeta(traitName);
  const targetNames = new Set([traitName.toLowerCase()]);
  if (meta) {
    if (meta.name) targetNames.add(meta.name.toLowerCase());
    if (meta.englishName) targetNames.add(meta.englishName.toLowerCase());
  }

  return allChampions.filter(c => {
    const cTraits = (c.traits || []).map(t => 
      (typeof t === 'string' ? t : t.name).toLowerCase()
    );
    return cTraits.some(ct => targetNames.has(ct));
  });
}

function showTraitTooltip(traitName, mouseEvent) {
  const tooltipEl = document.getElementById('trait-tooltip');
  if (!tooltipEl || !traitName) return;

  const meta = findTraitMeta(traitName);
  const displayName = meta ? meta.name : traitName;
  const englishName = (meta && meta.englishName && meta.englishName.toLowerCase() !== displayName.toLowerCase()) ? meta.englishName : '';
  const icon = (meta && meta.icon) ? meta.icon : '🎶';
  const description = (meta && meta.description) ? meta.description : `Tộc/Hệ kích hoạt các hiệu ứng đặc biệt và cộng dồn chỉ số khi đạt các mốc tướng tương ứng.`;

  const boardCount = getTraitBoardCount(traitName);

  // Lấy danh sách các mốc (tiers)
  let tiers = [];
  if (meta && meta.tiers && meta.tiers.length > 0) {
    tiers = meta.tiers;
  } else {
    const bpsStr = meta ? meta.breakpoints : '2,4,6';
    const bps = bpsStr.split(',').map(s => parseInt(s.trim(), 10)).filter(n => !isNaN(n));
    tiers = bps.map((lvl, idx) => {
      let badge = 'bronze';
      if (bps.length === 1) badge = 'gold';
      else if (idx === 1) badge = 'silver';
      else if (idx === 2) badge = 'gold';
      else if (idx >= 3) badge = 'prismatic';
      return {
        level: lvl,
        badge: badge,
        desc: `Kích hoạt mốc [${lvl}] tướng ${displayName}.`
      };
    });
  }

  // Xác định mốc cao nhất đang kích hoạt
  let highestActiveLevel = 0;
  tiers.forEach(t => {
    if (boardCount >= t.level) {
      highestActiveLevel = Math.max(highestActiveLevel, t.level);
    }
  });

  const isActiveTrait = highestActiveLevel > 0;
  const statusBadgeText = isActiveTrait 
    ? `✓ Kích hoạt (${boardCount} tướng)` 
    : (boardCount > 0 ? `Đang có: ${boardCount} tướng` : `Chưa có trên bàn cờ`);

  // Danh sách tướng thuộc tộc hệ này & danh sách tướng đã lên trận trên bàn cờ
  const traitChamps = getChampionsForTrait(traitName);
  const boardChampNames = new Set(
    Object.values(boardUnits)
      .filter(u => u && u.champion && u.champion.name)
      .map(u => u.champion.name.toLowerCase())
  );

  // Render Tiers HTML
  const tiersHtml = tiers.map(tier => {
    const isTierActive = boardCount >= tier.level;
    const badgeClass = `badge-${tier.badge || 'bronze'}`;
    return `
      <div class="tt-tier-row ${isTierActive ? 'active' : ''}">
        <span class="tt-tier-badge ${badgeClass}">${tier.level}</span>
        <div class="tt-tier-text">
          ${tier.desc}
          ${isTierActive ? '<span class="tt-tier-active-indicator">★ Đang kích hoạt</span>' : ''}
        </div>
      </div>
    `;
  }).join('');

  // Render Danh sách Tướng
  let champsHtml = '';
  if (traitChamps.length > 0) {
    champsHtml = `
      <div class="tt-champions-section">
        <div class="tt-champions-label">
          <span>TƯỚNG THUỘC TỘC/HỆ (${traitChamps.length})</span>
        </div>
        <div class="tt-champions-grid">
          ${traitChamps.map(c => {
            const isOnBoard = boardChampNames.has(c.name.toLowerCase());
            const statusClass = isOnBoard ? 'on-board' : 'off-board';
            const borderStyle = isOnBoard ? `border-color: var(--cost-${c.cost});` : '';
            const dotColorStyle = isOnBoard ? `color: var(--cost-${c.cost});` : '';
            return `
              <div class="tt-champ-thumb ${statusClass}" style="${borderStyle}" title="${c.name} (${c.cost} Vàng)${isOnBoard ? ' - Đã lên trận' : ' - Chưa có trên bàn cờ'}">
                <img src="${fixAssetUrl(c.avatarUrl || c.cardUrl)}" alt="${c.name}">
                <span class="tt-champ-cost-dot" style="${dotColorStyle}">${c.cost}</span>
              </div>
            `;
          }).join('')}
        </div>
      </div>
    `;
  }

  tooltipEl.innerHTML = `
    <div class="tt-header">
      <div class="tt-header-left">
        <div class="tt-icon-badge">${icon}</div>
        <div class="tt-title-group">
          <div class="tt-title">
            <span>${displayName}</span>
          </div>
          ${englishName ? `<div class="tt-subtitle">${englishName}</div>` : ''}
        </div>
      </div>
      <div class="tt-status-badge ${isActiveTrait ? 'active' : ''}">
        ${statusBadgeText}
      </div>
    </div>

    <div class="tt-desc">
      ${description}
    </div>

    <div class="tt-tiers-section">
      <div class="tt-tiers-title">CÁC MỐC KÍCH HOẠT & CHỈ SỐ</div>
      ${tiersHtml}
    </div>

    ${champsHtml}
  `;

  tooltipEl.style.display = 'block';
  positionTooltip(mouseEvent);
  requestAnimationFrame(() => {
    tooltipEl.classList.add('visible');
  });
  activeTooltipTrait = traitName;
}

function positionTooltip(e) {
  const tooltipEl = document.getElementById('trait-tooltip');
  if (!tooltipEl || tooltipEl.style.display === 'none') return;

  const tooltipWidth = tooltipEl.offsetWidth || 370;
  const tooltipHeight = tooltipEl.offsetHeight || 300;

  const mouseX = e.clientX;
  const mouseY = e.clientY;

  let left = mouseX + 16;
  let top = mouseY - 20;

  // Giới hạn biên màn hình bên phải
  if (left + tooltipWidth > window.innerWidth - 16) {
    left = mouseX - tooltipWidth - 16;
  }
  if (left < 10) left = 10;

  // Giới hạn biên màn hình bên dưới
  if (top + tooltipHeight > window.innerHeight - 16) {
    top = window.innerHeight - tooltipHeight - 16;
  }
  if (top < 10) top = 10;

  tooltipEl.style.left = `${left}px`;
  tooltipEl.style.top = `${top}px`;
}

function hideTraitTooltip() {
  const tooltipEl = document.getElementById('trait-tooltip');
  if (!tooltipEl) return;
  tooltipEl.classList.remove('visible');
  setTimeout(() => {
    if (!tooltipEl.classList.contains('visible')) {
      tooltipEl.style.display = 'none';
      activeTooltipTrait = null;
    }
  }, 160);
}

/* =========================================================================
   10. KẾT NỐI BACKEND: LƯU & XEM ĐỘI HÌNH (API /api/comps)
   ========================================================================= */
function getActiveTraitNamesOnBoard() {
  const uniqueNames = new Set();
  const counts = {};
  Object.values(boardUnits).forEach(u => {
    const cName = u.champion.name;
    if (uniqueNames.has(cName)) return;
    uniqueNames.add(cName);
    (u.champion.traits || []).forEach(t => {
      const tName = typeof t === 'string' ? t : t.name;
      counts[tName] = (counts[tName] || 0) + 1;
    });
  });
  return Object.entries(counts)
    .sort((a, b) => b[1] - a[1])
    .slice(0, 4)
    .map(([tName]) => tName);
}

function saveCompToLocalHome(record) {
  let list = [];
  try {
    list = JSON.parse(localStorage.getItem('tft_saved_comps') || '[]');
    if (!Array.isArray(list)) list = [];
  } catch {
    list = [];
  }
  const idx = list.findIndex(item => String(item.id) === String(record.id));
  if (idx >= 0) {
    list[idx] = record;
  } else {
    list.unshift(record);
  }
  localStorage.setItem('tft_saved_comps', JSON.stringify(list));
}

function loadPendingCompFromHome() {
  const raw = localStorage.getItem('tft_open_comp');
  if (!raw) return;
  localStorage.removeItem('tft_open_comp');

  try {
    const comp = JSON.parse(raw);
    if (!comp) return;

    currentCompId = comp.id || null;
    document.getElementById('comp-name').value = comp.name || 'Đội hình Remix Mới';
    if (comp.tier) document.getElementById('comp-tier').value = comp.tier;
    if (comp.playstyle) document.getElementById('comp-playstyle').value = comp.playstyle;

    Object.keys(boardUnits).forEach(k => delete boardUnits[k]);

    if (Array.isArray(comp.units) && comp.units.length > 0) {
      comp.units.forEach(u => {
        const champ = allChampions.find(c =>
          c.id === u.championId ||
          (u.championName && c.name.toLowerCase() === u.championName.toLowerCase())
        );
        if (!champ) return;
        const unitItems = (u.itemIds || [])
          .map(iid => allItems.find(it => it.id === iid))
          .filter(Boolean);
        const key = `${u.positionX}_${u.positionY}`;
        boardUnits[key] = {
          champion: champ,
          positionX: u.positionX,
          positionY: u.positionY,
          starLevel: u.starLevel || 1,
          isCarry: !!u.isCarry,
          items: unitItems.length ? unitItems : (u.items || [])
        };
      });
    } else if (Array.isArray(comp.champions) && comp.champions.length > 0) {
      // Auto-place meta comp champions onto empty hexes
      const slots = [
        [1, 0], [3, 0], [5, 0], [2, 1], [4, 1],
        [0, 3], [2, 3], [4, 3], [6, 3], [1, 2]
      ];
      comp.champions.forEach((cName, idx) => {
        if (idx >= slots.length) return;
        const champ = allChampions.find(c => c.name.toLowerCase() === String(cName).toLowerCase());
        if (!champ) return;
        const [x, y] = slots[idx];
        const recFiles = (comp.recommendedItems && comp.recommendedItems[champ.name]) || [];
        const recItems = recFiles
          .map(fn => allItems.find(it => (it.iconUrl || '').endsWith('/' + fn)))
          .filter(Boolean)
          .slice(0, 3);
        boardUnits[`${x}_${y}`] = {
          champion: champ,
          positionX: x,
          positionY: y,
          starLevel: 2,
          isCarry: recItems.length > 0 || idx === 2,
          items: recItems
        };
      });
    }

    selectedUnit = null;
    renderBoard();
    updateBoardStats();
    renderTraitSidebar();
    renderUnitDetails(null);
    showToast(`Đã nạp đội hình "${comp.name}" lên bàn cờ!`, 'success');
  } catch (err) {
    console.warn('Không thể nạp đội hình từ trang chủ:', err);
  }
}

async function saveTeamComp() {
  const name = document.getElementById('comp-name').value.trim() || 'Đội hình TFT Mới';
  const tier = document.getElementById('comp-tier').value;
  const playstyle = document.getElementById('comp-playstyle').value;

  const boardList = Object.values(boardUnits);
  const units = boardList.map(u => ({
    championId: u.champion.id,
    championName: u.champion.name,
    positionX: u.positionX,
    positionY: u.positionY,
    starLevel: u.starLevel || 1,
    isCarry: !!u.isCarry,
    itemIds: (u.items || []).map(i => i.id)
  }));

  if (units.length === 0) {
    showToast('Hãy thêm ít nhất 1 tướng lên bàn cờ trước khi lưu!', 'error');
    return;
  }

  const payload = {
    name,
    tier,
    playstyle,
    difficulty: 'Medium',
    description: `Tạo lúc ${new Date().toLocaleTimeString()} với ${units.length} tướng`,
    units
  };

  const localRecord = {
    id: currentCompId || ('local-' + Date.now()),
    name,
    tier,
    playstyle,
    isUserSaved: true,
    traits: getActiveTraitNamesOnBoard(),
    champions: boardList.map(u => u.champion.name),
    units,
    updatedAt: Date.now()
  };

  showToast('Đang lưu đội hình...', 'info');

  try {
    const url = (currentCompId && !String(currentCompId).startsWith('local-'))
      ? `${API_BASE}/comps/${currentCompId}`
      : `${API_BASE}/comps`;
    const method = (currentCompId && !String(currentCompId).startsWith('local-')) ? 'PUT' : 'POST';

    const res = await fetch(url, {
      method,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });

    if (!res.ok) throw new Error(`HTTP ${res.status}`);

    const saved = await res.json();
    currentCompId = saved.id;
    localRecord.id = saved.id;
  } catch (err) {
    console.warn('Backend offline, lưu đội hình vào localStorage để hiển thị trên Trang chủ:', err);
  }

  saveCompToLocalHome(localRecord);
  showToast(`Đã lưu "${localRecord.name}"! Đang đưa ra Trang chủ...`, 'success');
  setTimeout(() => {
    window.location.href = 'home.html';
  }, 650);
}

async function openSavedCompsModal() {
  const modal = document.getElementById('saved-comps-modal');
  const listEl = document.getElementById('saved-comps-list');
  modal.classList.add('active');
  listEl.innerHTML = '<div class="loading-spinner">Đang tải danh sách đội hình từ Backend...</div>';

  try {
    const res = await fetch(`${API_BASE}/comps`);
    if (!res.ok) throw new Error(`HTTP ${res.status}`);

    const comps = await res.json();
    if (comps.length === 0) {
      listEl.innerHTML = '<div class="empty-traits">Chưa có đội hình nào được lưu trong cơ sở dữ liệu.</div>';
      return;
    }

    listEl.innerHTML = comps.map(c => `
      <div class="saved-comp-card">
        <div class="saved-comp-info">
          <h4>${c.name}</h4>
          <div class="saved-comp-meta">
            <span>Bậc: <strong>${c.tier}</strong></span>
            <span>•</span>
            <span>Lối chơi: <strong>${c.playstyle}</strong></span>
            <span>•</span>
            <span>${c.units ? c.units.length : 0} tướng</span>
          </div>
        </div>
        <div class="saved-comp-actions">
          <button class="btn btn-primary" onclick="loadCompById(${c.id})">Tải Đội Hình</button>
          <button class="btn btn-outline" style="color: #ef4444;" onclick="deleteCompById(${c.id})">Xoá</button>
        </div>
      </div>
    `).join('');
  } catch (err) {
    console.error('Lỗi tải danh sách:', err);
    listEl.innerHTML = '<div class="empty-traits" style="color:#ef4444;">Không thể kết nối đến Backend. Hãy kiểm tra server đang chạy!</div>';
  }
}

async function loadCompById(id) {
  try {
    const res = await fetch(`${API_BASE}/comps/${id}`);
    if (!res.ok) throw new Error(`HTTP ${res.status}`);

    const comp = await res.json();
    currentCompId = comp.id;

    // Set meta inputs
    document.getElementById('comp-name').value = comp.name || '';
    if (comp.tier) document.getElementById('comp-tier').value = comp.tier;
    if (comp.playstyle) document.getElementById('comp-playstyle').value = comp.playstyle;

    // Clear board
    Object.keys(boardUnits).forEach(k => delete boardUnits[k]);

    // Populate units
    (comp.units || []).forEach(u => {
      const champ = allChampions.find(c => c.id === u.championId) || {
        id: u.championId,
        name: u.championName,
        cost: u.cost,
        avatarUrl: u.avatarUrl
      };

      const key = `${u.positionX}_${u.positionY}`;
      boardUnits[key] = {
        champion: champ,
        positionX: u.positionX,
        positionY: u.positionY,
        starLevel: u.starLevel || 1,
        isCarry: !!u.isCarry,
        items: u.items || []
      };
    });

    selectedUnit = null;
    renderBoard();
    updateBoardStats();
    renderTraitSidebar();
    renderUnitDetails(null);

    document.getElementById('saved-comps-modal').classList.remove('active');
    showToast(`Đã tải đội hình "${comp.name}" lên bàn cờ!`, 'success');
  } catch (err) {
    console.error('Lỗi tải đội hình:', err);
    showToast('Không thể tải đội hình này.', 'error');
  }
}

async function deleteCompById(id) {
  if (!confirm('Bạn có chắc muốn xoá đội hình này khỏi Backend?')) return;

  try {
    const res = await fetch(`${API_BASE}/comps/${id}`, { method: 'DELETE' });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);

    showToast('Đã xoá đội hình thành công!', 'success');
    openSavedCompsModal();
  } catch (err) {
    console.error('Lỗi khi xoá đội hình:', err);
    showToast('Không thể xoá đội hình.', 'error');
  }
}

/* =========================================================================
   11. SỰ KIỆN GIAO DIỆN & TRASH ZONE
   ========================================================================= */
function setupEventListeners() {
  // Search & Filter input
  const searchInput = document.getElementById('champion-search');
  searchInput.addEventListener('input', filterChampions);

  document.getElementById('clear-search').addEventListener('click', () => {
    searchInput.value = '';
    filterChampions();
  });

  // Cost filter buttons
  document.querySelectorAll('.cost-btn').forEach(btn => {
    btn.addEventListener('click', (e) => {
      document.querySelectorAll('.cost-btn').forEach(b => b.classList.remove('active'));
      e.currentTarget.classList.add('active');
      filterChampions();
    });
  });

  // Trait filter dropdown
  document.getElementById('trait-filter-select').addEventListener('change', filterChampions);

  // Item filter tabs
  document.querySelectorAll('.filter-tab').forEach(tab => {
    tab.addEventListener('click', (e) => {
      document.querySelectorAll('.filter-tab').forEach(t => t.classList.remove('active'));
      e.currentTarget.classList.add('active');
      const filter = e.currentTarget.dataset.filter;
      if (filter === 'all') {
        renderItemInventory(allItems);
      } else {
        renderItemInventory(allItems.filter(i => i.category === filter));
      }
    });
  });

  // Setup Layout Resizer (Chỉnh sửa khung hình giữa Kho tướng và Bàn cờ)
  initLayoutResizer();

  // Reset Button
  document.getElementById('btn-reset').addEventListener('click', () => {
    if (Object.keys(boardUnits).length === 0) return;
    if (confirm('Bạn có chắc muốn xoá toàn bộ tướng trên bàn cờ?')) {
      Object.keys(boardUnits).forEach(k => delete boardUnits[k]);
      selectedUnit = null;
      currentCompId = null;
      renderBoard();
      updateBoardStats();
      renderTraitSidebar();
      renderUnitDetails(null);
      showToast('Đã làm mới bàn cờ!', 'info');
    }
  });

  // Save Button
  document.getElementById('btn-save-comp').addEventListener('click', saveTeamComp);

  // Saved Comps Modal Button
  document.getElementById('btn-saved-comps').addEventListener('click', openSavedCompsModal);
  document.getElementById('btn-close-modal').addEventListener('click', () => {
    document.getElementById('saved-comps-modal').classList.remove('active');
  });

  // Trash Zone Drag & Drop
  const trashZone = document.getElementById('trash-zone');
  trashZone.addEventListener('dragover', (e) => {
    e.preventDefault();
    trashZone.classList.add('drag-over');
  });
  trashZone.addEventListener('dragleave', () => {
    trashZone.classList.remove('drag-over');
  });
  trashZone.addEventListener('drop', (e) => {
    e.preventDefault();
    trashZone.classList.remove('drag-over');
    const raw = e.dataTransfer.getData('text/plain');
    if (!raw) return;
    try {
      const data = JSON.parse(raw);
      if (data.type === 'champion_move') {
        removeUnitAt(data.fromX, data.fromY);
      }
    } catch (err) {}
  });

  // =========================================================================
  // HOVER TOOLTIP SỰ KIỆN: KHI LIA CHUỘT VÀO BẤT KỲ TỘC/HỆ NÀO
  // =========================================================================
  document.addEventListener('mouseover', (e) => {
    const target = e.target.closest('[data-trait]');
    if (target) {
      const traitName = target.dataset.trait;
      if (traitName) {
        showTraitTooltip(traitName, e);
      }
    }
  });

  document.addEventListener('mousemove', (e) => {
    if (activeTooltipTrait) {
      const target = e.target.closest('[data-trait]');
      if (target) {
        positionTooltip(e);
      }
    }
  });

  document.addEventListener('mouseout', (e) => {
    const target = e.target.closest('[data-trait]');
    if (target) {
      const related = e.relatedTarget ? e.relatedTarget.closest('[data-trait]') : null;
      if (!related || related.dataset.trait !== target.dataset.trait) {
        hideTraitTooltip();
      }
    }
  });
}

/* =========================================================================
   12. BỘ ĐIỀU CHỈNH KHUNG HÌNH (RESIZER GIỮA SÀN VÀ KHO TƯỚNG)
   ========================================================================= */
function initLayoutResizer() {
  const resizer = document.getElementById('layout-resizer');
  const poolSection = document.getElementById('champion-pool-section');
  const poolGrid = document.getElementById('champion-pool-grid');
  if (!resizer || !poolSection || !poolGrid) return;

  // Restore saved height from localStorage
  const savedHeight = localStorage.getItem('tft_pool_height');
  if (savedHeight) {
    applyPoolHeight(parseInt(savedHeight, 10));
  }

  // 1. Mouse Dragging
  let isDragging = false;
  let startY = 0;
  let startHeight = 0;

  resizer.addEventListener('mousedown', (e) => {
    // If clicking preset buttons, don't trigger drag
    if (e.target.closest('.preset-btn')) return;

    isDragging = true;
    startY = e.clientY;
    startHeight = poolGrid.offsetHeight || 240;
    resizer.classList.add('is-dragging');
    document.body.style.cursor = 'ns-resize';
    e.preventDefault();
  });

  window.addEventListener('mousemove', (e) => {
    if (!isDragging) return;
    // Moving mouse UP increases pool height, DOWN decreases it
    const dy = startY - e.clientY;
    let newHeight = startHeight + dy;
    newHeight = Math.max(100, Math.min(480, newHeight)); // Clamp 100px - 480px

    applyPoolHeight(newHeight);
  });

  window.addEventListener('mouseup', () => {
    if (isDragging) {
      isDragging = false;
      resizer.classList.remove('is-dragging');
      document.body.style.cursor = '';
      const finalHeight = parseInt(getComputedStyle(document.documentElement).getPropertyValue('--pool-height') || '240', 10);
      localStorage.setItem('tft_pool_height', finalHeight);
    }
  });

  // 2. Preset Buttons Click
  document.querySelectorAll('.preset-btn[data-height]').forEach(btn => {
    btn.addEventListener('click', (e) => {
      document.querySelectorAll('.preset-btn[data-height]').forEach(b => b.classList.remove('active'));
      e.currentTarget.classList.add('active');
      const h = parseInt(e.currentTarget.dataset.height, 10);
      poolSection.classList.remove('collapsed');
      applyPoolHeight(h);
      localStorage.setItem('tft_pool_height', h);
      showToast(`Đã đổi khung hình kho tướng: ${e.currentTarget.textContent}`, 'info');
    });
  });

  // 3. Toggle Button
  const toggleBtn = document.getElementById('btn-toggle-pool');
  if (toggleBtn) {
    toggleBtn.addEventListener('click', () => {
      poolSection.classList.toggle('collapsed');
      const isCollapsed = poolSection.classList.contains('collapsed');
      showToast(isCollapsed ? 'Đã thu gọn kho tướng!' : 'Đã hiển thị kho tướng!', 'info');
    });
  }
}

function applyPoolHeight(heightPx) {
  document.documentElement.style.setProperty('--pool-height', `${heightPx}px`);

  // Update active preset button highlight
  document.querySelectorAll('.preset-btn[data-height]').forEach(b => {
    const val = parseInt(b.dataset.height, 10);
    if (Math.abs(val - heightPx) < 25) {
      b.classList.add('active');
    } else {
      b.classList.remove('active');
    }
  });
}

/* =========================================================================
   13. TOAST NOTIFICATION
   ========================================================================= */
let toastTimeout = null;
function showToast(message, type = 'info') {
  const toast = document.getElementById('toast');
  toast.textContent = message;
  toast.className = `toast show ${type}`;

  if (toastTimeout) clearTimeout(toastTimeout);
  toastTimeout = setTimeout(() => {
    toast.className = 'toast';
  }, 3500);
}

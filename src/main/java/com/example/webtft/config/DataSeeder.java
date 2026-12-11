package com.example.webtft.config;

import com.example.webtft.entity.*;
import com.example.webtft.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final TraitRepository traitRepository;
    private final ChampionRepository championRepository;
    private final ItemRepository itemRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (championRepository.count() < 93 || itemRepository.count() < 20) {
            log.info(">>> Khởi tạo dữ liệu ĐTCL: Tộc/Hệ, Tướng và Trang bị...");

            // 1. Lưu các Trang bị
            Optional<Item> opt_1 = itemRepository.findByName("Vuốt Bẫy Ánh Sáng (Banshee's Silence)");
            if (opt_1.isEmpty()) {
                itemRepository.save(new Item(null, "Vuốt Bẫy Ánh Sáng (Banshee's Silence)", "images/items/banshees_silence.png", "Cho cả đội khiên chặn kỹ năng đầu tiên của kẻ địch, +250 Máu."));
            } else {
                Item item = opt_1.get();
                item.setIconUrl("images/items/banshees_silence.png");
                item.setDescription("Cho cả đội khiên chặn kỹ năng đầu tiên của kẻ địch, +250 Máu.");
                itemRepository.save(item);
            }
            Optional<Item> opt_2 = itemRepository.findByName("Huyết Kiếm Ánh Sáng (Blessed Bloodthirster)");
            if (opt_2.isEmpty()) {
                itemRepository.save(new Item(null, "Huyết Kiếm Ánh Sáng (Blessed Bloodthirster)", "images/items/blessed_bloodthirster.png", "40% Hút Máu Toàn Phần, khi xuống dưới 40% máu nhận lá chắn 40% máu tối đa."));
            } else {
                Item item = opt_2.get();
                item.setIconUrl("images/items/blessed_bloodthirster.png");
                item.setDescription("40% Hút Máu Toàn Phần, khi xuống dưới 40% máu nhận lá chắn 40% máu tối đa.");
                itemRepository.save(item);
            }
            Optional<Item> opt_3 = itemRepository.findByName("Bùa Xanh Ánh Sáng (Blue Blessing)");
            if (opt_3.isEmpty()) {
                itemRepository.save(new Item(null, "Bùa Xanh Ánh Sáng (Blue Blessing)", "images/items/blue_blessing.png", "Giảm 10 Năng Lượng tối đa, hồi 20 Năng Lượng và tăng 25% sát thương sau khi tung chiêu."));
            } else {
                Item item = opt_3.get();
                item.setIconUrl("images/items/blue_blessing.png");
                item.setDescription("Giảm 10 Năng Lượng tối đa, hồi 20 Năng Lượng và tăng 25% sát thương sau khi tung chiêu.");
                itemRepository.save(item);
            }
            Optional<Item> opt_4 = itemRepository.findByName("Áo Choàng Bóng Đêm Ánh Sáng (Brink of Dawn)");
            if (opt_4.isEmpty()) {
                itemRepository.save(new Item(null, "Áo Choàng Bóng Đêm Ánh Sáng (Brink of Dawn)", "images/items/brink_of_dawn.png", "Khi xuống dưới 60% máu, tàng hình và miễn nhiễm khống chế, tăng 50% Tốc Độ Đánh."));
            } else {
                Item item = opt_4.get();
                item.setIconUrl("images/items/brink_of_dawn.png");
                item.setDescription("Khi xuống dưới 60% máu, tàng hình và miễn nhiễm khống chế, tăng 50% Tốc Độ Đánh.");
                itemRepository.save(item);
            }
            Optional<Item> opt_5 = itemRepository.findByName("Chén Sức Mạnh Ánh Sáng (Chalice of Charity)");
            if (opt_5.isEmpty()) {
                itemRepository.save(new Item(null, "Chén Sức Mạnh Ánh Sáng (Chalice of Charity)", "images/items/chalice_of_charity.png", "Tăng 45 SMPT và 10% Hút Máu cho chủ sở hữu và 2 đồng minh bên cạnh."));
            } else {
                Item item = opt_5.get();
                item.setIconUrl("images/items/chalice_of_charity.png");
                item.setDescription("Tăng 45 SMPT và 10% Hút Máu cho chủ sở hữu và 2 đồng minh bên cạnh.");
                itemRepository.save(item);
            }
            Optional<Item> opt_6 = itemRepository.findByName("Nỏ Sét Ánh Sáng (Covalent Spark)");
            if (opt_6.isEmpty()) {
                itemRepository.save(new Item(null, "Nỏ Sét Ánh Sáng (Covalent Spark)", "images/items/covalent_spark.png", "Giảm 50% Kháng Phép kẻ địch trong 3 ô, giật sét bằng 250% năng lượng khi địch dùng chiêu."));
            } else {
                Item item = opt_6.get();
                item.setIconUrl("images/items/covalent_spark.png");
                item.setDescription("Giảm 50% Kháng Phép kẻ địch trong 3 ô, giật sét bằng 250% năng lượng khi địch dùng chiêu.");
                itemRepository.save(item);
            }
            Optional<Item> opt_7 = itemRepository.findByName("Diệt Khổng Lồ Ánh Sáng (Demon Slayer)");
            if (opt_7.isEmpty()) {
                itemRepository.save(new Item(null, "Diệt Khổng Lồ Ánh Sáng (Demon Slayer)", "images/items/demon_slayer.png", "Tăng 50% SMCK & SMPT, gây thêm 60% sát thương lên kẻ địch máu lớn (>1600)."));
            } else {
                Item item = opt_7.get();
                item.setIconUrl("images/items/demon_slayer.png");
                item.setDescription("Tăng 50% SMCK & SMPT, gây thêm 60% sát thương lên kẻ địch máu lớn (>1600).");
                itemRepository.save(item);
            }
            Optional<Item> opt_8 = itemRepository.findByName("Vuốt Rồng Ánh Sáng (Dragon's Will)");
            if (opt_8.isEmpty()) {
                itemRepository.save(new Item(null, "Vuốt Rồng Ánh Sáng (Dragon's Will)", "images/items/dragons_will.png", "Tăng 115 Kháng Phép, hồi 10% máu tối đa mỗi 1.5 giây."));
            } else {
                Item item = opt_8.get();
                item.setIconUrl("images/items/dragons_will.png");
                item.setDescription("Tăng 115 Kháng Phép, hồi 10% máu tối đa mỗi 1.5 giây.");
                itemRepository.save(item);
            }
            Optional<Item> opt_9 = itemRepository.findByName("Thú Tượng Thạch Giáp Ánh Sáng (Dvarapala Stoneplate)");
            if (opt_9.isEmpty()) {
                itemRepository.save(new Item(null, "Thú Tượng Thạch Giáp Ánh Sáng (Dvarapala Stoneplate)", "images/items/dvarapala_stoneplate.png", "+25 Giáp & Kháng Phép mỗi kẻ địch nhắm vào, hồi 2% máu tối đa."));
            } else {
                Item item = opt_9.get();
                item.setIconUrl("images/items/dvarapala_stoneplate.png");
                item.setDescription("+25 Giáp & Kháng Phép mỗi kẻ địch nhắm vào, hồi 2% máu tối đa.");
                itemRepository.save(item);
            }
            Optional<Item> opt_10 = itemRepository.findByName("Cung Xanh Ánh Sáng (Eternal Whisper)");
            if (opt_10.isEmpty()) {
                itemRepository.save(new Item(null, "Cung Xanh Ánh Sáng (Eternal Whisper)", "images/items/eternal_whisper.png", "Đòn đánh chí mạng giảm 50% Giáp mục tiêu và tăng 35% SMCK."));
            } else {
                Item item = opt_10.get();
                item.setIconUrl("images/items/eternal_whisper.png");
                item.setDescription("Đòn đánh chí mạng giảm 50% Giáp mục tiêu và tăng 35% SMCK.");
                itemRepository.save(item);
            }
            Optional<Item> opt_11 = itemRepository.findByName("Bàn Tay Công Lý Ánh Sáng (Fist of Fairness)");
            if (opt_11.isEmpty()) {
                itemRepository.save(new Item(null, "Bàn Tay Công Lý Ánh Sáng (Fist of Fairness)", "images/items/fist_of_fairness.png", "+50% SMCK/SMPT và +30% Hút Máu Toàn Phần."));
            } else {
                Item item = opt_11.get();
                item.setIconUrl("images/items/fist_of_fairness.png");
                item.setDescription("+50% SMCK/SMPT và +30% Hút Máu Toàn Phần.");
                itemRepository.save(item);
            }
            Optional<Item> opt_12 = itemRepository.findByName("Tim Băng Ánh Sáng (Frozen Heart Of Gold)");
            if (opt_12.isEmpty()) {
                itemRepository.save(new Item(null, "Tim Băng Ánh Sáng (Frozen Heart Of Gold)", "images/items/frozen_heart_of_gold.png", "Giảm 50% Tốc Độ Đánh của kẻ địch trong vòng 2 ô."));
            } else {
                Item item = opt_12.get();
                item.setIconUrl("images/items/frozen_heart_of_gold.png");
                item.setDescription("Giảm 50% Tốc Độ Đánh của kẻ địch trong vòng 2 ô.");
                itemRepository.save(item);
            }
            Optional<Item> opt_13 = itemRepository.findByName("Găng Bảo Thạch Ánh Sáng (Glamorous Gauntlet)");
            if (opt_13.isEmpty()) {
                itemRepository.save(new Item(null, "Găng Bảo Thạch Ánh Sáng (Glamorous Gauntlet)", "images/items/glamorous_gauntlet.png", "Kỹ năng có thể chí mạng, +55 SMPT và +75% Tỉ Lệ Chí Mạng."));
            } else {
                Item item = opt_13.get();
                item.setIconUrl("images/items/glamorous_gauntlet.png");
                item.setDescription("Kỹ năng có thể chí mạng, +55 SMPT và +75% Tỉ Lệ Chí Mạng.");
                itemRepository.save(item);
            }
            Optional<Item> opt_14 = itemRepository.findByName("Cuồng Đao Guinsoo Ánh Sáng (Guinsoo's Reckoning)");
            if (opt_14.isEmpty()) {
                itemRepository.save(new Item(null, "Cuồng Đao Guinsoo Ánh Sáng (Guinsoo's Reckoning)", "images/items/guinsoos_reckoning.png", "Mỗi đòn đánh tăng 10% Tốc Độ Đánh cộng dồn vô hạn."));
            } else {
                Item item = opt_14.get();
                item.setIconUrl("images/items/guinsoos_reckoning.png");
                item.setDescription("Mỗi đòn đánh tăng 10% Tốc Độ Đánh cộng dồn vô hạn.");
                itemRepository.save(item);
            }
            Optional<Item> opt_15 = itemRepository.findByName("Kiếm Súng Hextech Ánh Sáng (Hextech Lifeblade)");
            if (opt_15.isEmpty()) {
                itemRepository.save(new Item(null, "Kiếm Súng Hextech Ánh Sáng (Hextech Lifeblade)", "images/items/hextech_lifeblade.png", "35% Hút Máu Toàn Phần cho bản thân và đồng minh thấp máu nhất."));
            } else {
                Item item = opt_15.get();
                item.setIconUrl("images/items/hextech_lifeblade.png");
                item.setDescription("35% Hút Máu Toàn Phần cho bản thân và đồng minh thấp máu nhất.");
                itemRepository.save(item);
            }
            Optional<Item> opt_16 = itemRepository.findByName("Dây Chuyền Solari Ánh Sáng (Locket of Targon Prime)");
            if (opt_16.isEmpty()) {
                itemRepository.save(new Item(null, "Dây Chuyền Solari Ánh Sáng (Locket of Targon Prime)", "images/items/locket_of_targon_prime.png", "Tạo lá chắn 600 Máu cho chủ sở hữu và đồng minh cùng hàng trong 60 giây."));
            } else {
                Item item = opt_16.get();
                item.setIconUrl("images/items/locket_of_targon_prime.png");
                item.setDescription("Tạo lá chắn 600 Máu cho chủ sở hữu và đồng minh cùng hàng trong 60 giây.");
                itemRepository.save(item);
            }
            Optional<Item> opt_17 = itemRepository.findByName("Kiếm Tử Thần Ánh Sáng (Luminous Deathblade)");
            if (opt_17.isEmpty()) {
                itemRepository.save(new Item(null, "Kiếm Tử Thần Ánh Sáng (Luminous Deathblade)", "images/items/luminous_deathblade.png", "Tăng 105% Sát Thương Vật Lý."));
            } else {
                Item item = opt_17.get();
                item.setIconUrl("images/items/luminous_deathblade.png");
                item.setDescription("Tăng 105% Sát Thương Vật Lý.");
                itemRepository.save(item);
            }
            Optional<Item> opt_18 = itemRepository.findByName("Phong Kiếm Ánh Sáng (Mistral)");
            if (opt_18.isEmpty()) {
                itemRepository.save(new Item(null, "Phong Kiếm Ánh Sáng (Mistral)", "images/items/mistral.png", "Lốc 1 kẻ địch đối diện trong 8 giây, tăng 20% Tốc Độ Đánh cho cả đội."));
            } else {
                Item item = opt_18.get();
                item.setIconUrl("images/items/mistral.png");
                item.setDescription("Lốc 1 kẻ địch đối diện trong 8 giây, tăng 20% Tốc Độ Đánh cho cả đội.");
                itemRepository.save(item);
            }
            Optional<Item> opt_19 = itemRepository.findByName("Quỷ Thư Morello Ánh Sáng (More More-ellonomicon)");
            if (opt_19.isEmpty()) {
                itemRepository.save(new Item(null, "Quỷ Thư Morello Ánh Sáng (More More-ellonomicon)", "images/items/more_more_ellonomicon.png", "Thiêu đốt 3% máu tối đa mỗi giây và gây 33% Vết Thương Sâu trong 30 giây."));
            } else {
                Item item = opt_19.get();
                item.setIconUrl("images/items/more_more_ellonomicon.png");
                item.setDescription("Thiêu đốt 3% máu tối đa mỗi giây và gây 33% Vết Thương Sâu trong 30 giây.");
                itemRepository.save(item);
            }
            Optional<Item> opt_20 = itemRepository.findByName("Khăn Giải Thuật Ánh Sáng (Quickestsilver)");
            if (opt_20.isEmpty()) {
                itemRepository.save(new Item(null, "Khăn Giải Thuật Ánh Sáng (Quickestsilver)", "images/items/quickestsilver.png", "Miễn nhiễm khống chế trong 30 giây và tăng 50% Tốc Độ Đánh."));
            } else {
                Item item = opt_20.get();
                item.setIconUrl("images/items/quickestsilver.png");
                item.setDescription("Miễn nhiễm khống chế trong 30 giây và tăng 50% Tốc Độ Đánh.");
                itemRepository.save(item);
            }
            Optional<Item> opt_21 = itemRepository.findByName("Mũ Phù Thủy Rabadon Ánh Sáng (Rabadon's Ascended Deathcap)");
            if (opt_21.isEmpty()) {
                itemRepository.save(new Item(null, "Mũ Phù Thủy Rabadon Ánh Sáng (Rabadon's Ascended Deathcap)", "images/items/rabadons_ascended_deathcap.png", "Tăng 110 Sức Mạnh Phép Thuật."));
            } else {
                Item item = opt_21.get();
                item.setIconUrl("images/items/rabadons_ascended_deathcap.png");
                item.setDescription("Tăng 110 Sức Mạnh Phép Thuật.");
                itemRepository.save(item);
            }
            Optional<Item> opt_22 = itemRepository.findByName("Dây Chuyền Chuộc Tội Ánh Sáng (Radiant Redemption)");
            if (opt_22.isEmpty()) {
                itemRepository.save(new Item(null, "Dây Chuyền Chuộc Tội Ánh Sáng (Radiant Redemption)", "images/items/radiant_redemption.png", "Hồi 25% máu đã mất cho đồng minh xung quanh mỗi 5 giây, giảm 25% sát thương diện rộng."));
            } else {
                Item item = opt_22.get();
                item.setIconUrl("images/items/radiant_redemption.png");
                item.setDescription("Hồi 25% máu đã mất cho đồng minh xung quanh mỗi 5 giây, giảm 25% sát thương diện rộng.");
                itemRepository.save(item);
            }
            Optional<Item> opt_23 = itemRepository.findByName("Đại Bác Liên Thanh Ánh Sáng (Rapid Lightcannon)");
            if (opt_23.isEmpty()) {
                itemRepository.save(new Item(null, "Đại Bác Liên Thanh Ánh Sáng (Rapid Lightcannon)", "images/items/rapid_lightcannon.png", "Tăng 100% Tốc Độ Đánh và +2 Tầm Đánh."));
            } else {
                Item item = opt_23.get();
                item.setIconUrl("images/items/rapid_lightcannon.png");
                item.setDescription("Tăng 100% Tốc Độ Đánh và +2 Tầm Đánh.");
                itemRepository.save(item);
            }
            Optional<Item> opt_24 = itemRepository.findByName("Găng Đạo Tặc Ánh Sáng (Rascal's Gloves)");
            if (opt_24.isEmpty()) {
                itemRepository.save(new Item(null, "Găng Đạo Tặc Ánh Sáng (Rascal's Gloves)", "images/items/rascals_gloves.png", "Mỗi vòng đấu nhận 2 Trang Bị Ánh Sáng ngẫu nhiên cực mạnh."));
            } else {
                Item item = opt_24.get();
                item.setIconUrl("images/items/rascals_gloves.png");
                item.setDescription("Mỗi vòng đấu nhận 2 Trang Bị Ánh Sáng ngẫu nhiên cực mạnh.");
                itemRepository.save(item);
            }
            Optional<Item> opt_25 = itemRepository.findByName("Giáp Gai Ánh Sáng (Rosethorn Vest)");
            if (opt_25.isEmpty()) {
                itemRepository.save(new Item(null, "Giáp Gai Ánh Sáng (Rosethorn Vest)", "images/items/rosethorn_vest.png", "+120 Giáp, giảm 70% sát thương chí mạng phải nhận và phản lại 200 sát thương phép."));
            } else {
                Item item = opt_25.get();
                item.setIconUrl("images/items/rosethorn_vest.png");
                item.setDescription("+120 Giáp, giảm 70% sát thương chí mạng phải nhận và phản lại 200 sát thương phép.");
                itemRepository.save(item);
            }
            Optional<Item> opt_26 = itemRepository.findByName("Cuồng Cung Runaan Ánh Sáng (Runaan's Tempest)");
            if (opt_26.isEmpty()) {
                itemRepository.save(new Item(null, "Cuồng Cung Runaan Ánh Sáng (Runaan's Tempest)", "images/items/runaans_tempest.png", "Bắn thêm tia phụ gây 110% sát thương vật lý."));
            } else {
                Item item = opt_26.get();
                item.setIconUrl("images/items/runaans_tempest.png");
                item.setDescription("Bắn thêm tia phụ gây 110% sát thương vật lý.");
                itemRepository.save(item);
            }
            Optional<Item> opt_27 = itemRepository.findByName("Áo Choàng Tĩnh Lặng Ánh Sáng (Shroud of Reverance)");
            if (opt_27.isEmpty()) {
                itemRepository.save(new Item(null, "Áo Choàng Tĩnh Lặng Ánh Sáng (Shroud of Reverance)", "images/items/shroud_of_reverance.png", "Bắn tia năng lượng tăng 50% năng lượng dùng chiêu của kẻ địch."));
            } else {
                Item item = opt_27.get();
                item.setIconUrl("images/items/shroud_of_reverance.png");
                item.setDescription("Bắn tia năng lượng tăng 50% năng lượng dùng chiêu của kẻ địch.");
                itemRepository.save(item);
            }
            Optional<Item> opt_28 = itemRepository.findByName("Ngọn Giáo Shojin Ánh Sáng (Spear of Hirana)");
            if (opt_28.isEmpty()) {
                itemRepository.save(new Item(null, "Ngọn Giáo Shojin Ánh Sáng (Spear of Hirana)", "images/items/spear_of_hirana.png", "Đòn đánh hồi thêm 10 Năng Lượng và tăng 45 SMPT."));
            } else {
                Item item = opt_28.get();
                item.setIconUrl("images/items/spear_of_hirana.png");
                item.setDescription("Đòn đánh hồi thêm 10 Năng Lượng và tăng 45 SMPT.");
                itemRepository.save(item);
            }
            Optional<Item> opt_29 = itemRepository.findByName("Dao Điện Statikk Ánh Sáng (Statikk Favor)");
            if (opt_29.isEmpty()) {
                itemRepository.save(new Item(null, "Dao Điện Statikk Ánh Sáng (Statikk Favor)", "images/items/statikk_favor.png", "Đòn đánh thứ 3 giật sét qua 8 mục tiêu, giảm 50% Kháng Phép."));
            } else {
                Item item = opt_29.get();
                item.setIconUrl("images/items/statikk_favor.png");
                item.setDescription("Đòn đánh thứ 3 giật sét qua 8 mục tiêu, giảm 50% Kháng Phép.");
                itemRepository.save(item);
            }
            Optional<Item> opt_30 = itemRepository.findByName("Áo Choàng Lửa Ánh Sáng (Sunlight Cape)");
            if (opt_30.isEmpty()) {
                itemRepository.save(new Item(null, "Áo Choàng Lửa Ánh Sáng (Sunlight Cape)", "images/items/sunlight_cape.png", "Thiêu đốt kẻ địch trong 3 ô gây 2% máu tối đa mỗi giây, hồi 60 máu mỗi 2 giây."));
            } else {
                Item item = opt_30.get();
                item.setIconUrl("images/items/sunlight_cape.png");
                item.setDescription("Thiêu đốt kẻ địch trong 3 ô gây 2% máu tối đa mỗi giây, hồi 60 máu mỗi 2 giây.");
                itemRepository.save(item);
            }
            Optional<Item> opt_31 = itemRepository.findByName("Quyền Năng Khổng Lồ Ánh Sáng (Titan's Vow)");
            if (opt_31.isEmpty()) {
                itemRepository.save(new Item(null, "Quyền Năng Khổng Lồ Ánh Sáng (Titan's Vow)", "images/items/titans_vow.png", "+3% SMCK & +3 SMPT mỗi stack (tối đa 25), đủ stack nhận 50 Giáp & Kháng Phép."));
            } else {
                Item item = opt_31.get();
                item.setIconUrl("images/items/titans_vow.png");
                item.setDescription("+3% SMCK & +3 SMPT mỗi stack (tối đa 25), đủ stack nhận 50 Giáp & Kháng Phép.");
                itemRepository.save(item);
            }
            Optional<Item> opt_32 = itemRepository.findByName("Quyền Trượng Thiên Thần Ánh Sáng (Urf-Angel's Staff)");
            if (opt_32.isEmpty()) {
                itemRepository.save(new Item(null, "Quyền Trượng Thiên Thần Ánh Sáng (Urf-Angel's Staff)", "images/items/urf_angels_staff.png", "Mỗi 4 giây tăng 35 Sức Mạnh Phép Thuật."));
            } else {
                Item item = opt_32.get();
                item.setIconUrl("images/items/urf_angels_staff.png");
                item.setDescription("Mỗi 4 giây tăng 35 Sức Mạnh Phép Thuật.");
                itemRepository.save(item);
            }
            Optional<Item> opt_33 = itemRepository.findByName("Giáp Máu Warmog Ánh Sáng (Warmog's Pride)");
            if (opt_33.isEmpty()) {
                itemRepository.save(new Item(null, "Giáp Máu Warmog Ánh Sáng (Warmog's Pride)", "images/items/warmogs_pride.png", "Tăng 1300 Máu tối đa và hồi 1% Máu mỗi giây."));
            } else {
                Item item = opt_33.get();
                item.setIconUrl("images/items/warmogs_pride.png");
                item.setDescription("Tăng 1300 Máu tối đa và hồi 1% Máu mỗi giây.");
                itemRepository.save(item);
            }
            Optional<Item> opt_34 = itemRepository.findByName("Tụ Khí Zeke Ánh Sáng (Zeke's Harmony)");
            if (opt_34.isEmpty()) {
                itemRepository.save(new Item(null, "Tụ Khí Zeke Ánh Sáng (Zeke's Harmony)", "images/items/zekes_harmony.png", "Tăng 50% Tốc Độ Đánh và 10% Hút Máu cho chủ sở hữu và 2 đồng minh bên cạnh."));
            } else {
                Item item = opt_34.get();
                item.setIconUrl("images/items/zekes_harmony.png");
                item.setDescription("Tăng 50% Tốc Độ Đánh và 10% Hút Máu cho chủ sở hữu và 2 đồng minh bên cạnh.");
                itemRepository.save(item);
            }
            Optional<Item> opt_35 = itemRepository.findByName("Vô Cực Kiếm Ánh Sáng (Zenith Edge)");
            if (opt_35.isEmpty()) {
                itemRepository.save(new Item(null, "Vô Cực Kiếm Ánh Sáng (Zenith Edge)", "images/items/zenith_edge.png", "Tăng 65% Sát Thương Vật Lý và 75% Tỉ Lệ Chí Mạng."));
            } else {
                Item item = opt_35.get();
                item.setIconUrl("images/items/zenith_edge.png");
                item.setDescription("Tăng 65% Sát Thương Vật Lý và 75% Tỉ Lệ Chí Mạng.");
                itemRepository.save(item);
            }
            Optional<Item> opt_36 = itemRepository.findByName("Thông Đạo Zz'Rot Ánh Sáng (Zz'Rot's Invitation)");
            if (opt_36.isEmpty()) {
                itemRepository.save(new Item(null, "Thông Đạo Zz'Rot Ánh Sáng (Zz'Rot's Invitation)", "images/items/zzrots_invitation.png", "Khi chết triệu hồi Bọ Hư Không Ánh Sáng cực khỏe khiêu khích kẻ địch."));
            } else {
                Item item = opt_36.get();
                item.setIconUrl("images/items/zzrots_invitation.png");
                item.setDescription("Khi chết triệu hồi Bọ Hư Không Ánh Sáng cực khỏe khiêu khích kẻ địch.");
                itemRepository.save(item);
            }
            // 2. Lưu các Tộc/Hệ
            Map<String, Trait> traitMap = new HashMap<>();
            for (Trait t : traitRepository.findAll()) {
                traitMap.put(t.getName(), t);
            }

            if (!traitMap.containsKey("One Monster Band")) {
                Trait t = traitRepository.save(new Trait(null, "One Monster Band", "", "1"));
                traitMap.put("One Monster Band", t);
            }
            if (!traitMap.containsKey("Boy Band")) {
                Trait t = traitRepository.save(new Trait(null, "Boy Band", "", "1"));
                traitMap.put("Boy Band", t);
            }
            if (!traitMap.containsKey("Choreographer")) {
                Trait t = traitRepository.save(new Trait(null, "Choreographer", "", "2,4,6"));
                traitMap.put("Choreographer", t);
            }
            if (!traitMap.containsKey("Jazz")) {
                Trait t = traitRepository.save(new Trait(null, "Jazz", "", "2,3,4"));
                traitMap.put("Jazz", t);
            }
            if (!traitMap.containsKey("Slayer")) {
                Trait t = traitRepository.save(new Trait(null, "Slayer", "", "2,4,6"));
                traitMap.put("Slayer", t);
            }
            if (!traitMap.containsKey("Producer")) {
                Trait t = traitRepository.save(new Trait(null, "Producer", "", "1"));
                traitMap.put("Producer", t);
            }
            if (!traitMap.containsKey("Collab")) {
                Trait t = traitRepository.save(new Trait(null, "Collab", "", "2,3,4,5"));
                traitMap.put("Collab", t);
            }
            if (!traitMap.containsKey("K/DA")) {
                Trait t = traitRepository.save(new Trait(null, "K/DA", "", "3,5,7,10"));
                traitMap.put("K/DA", t);
            }
            if (!traitMap.containsKey("Heartsteel")) {
                Trait t = traitRepository.save(new Trait(null, "Heartsteel", "", "3,5,7,10"));
                traitMap.put("Heartsteel", t);
            }
            if (!traitMap.containsKey("Record Mogul")) {
                Trait t = traitRepository.save(new Trait(null, "Record Mogul", "", "1"));
                traitMap.put("Record Mogul", t);
            }
            if (!traitMap.containsKey("Manager")) {
                Trait t = traitRepository.save(new Trait(null, "Manager", "", "2,3"));
                traitMap.put("Manager", t);
            }
            if (!traitMap.containsKey("Ionic Spark")) {
                Trait t = traitRepository.save(new Trait(null, "Ionic Spark", "", "2,4,6,8"));
                traitMap.put("Ionic Spark", t);
            }
            if (!traitMap.containsKey("Melodic Heart")) {
                Trait t = traitRepository.save(new Trait(null, "Melodic Heart", "", "1"));
                traitMap.put("Melodic Heart", t);
            }
            if (!traitMap.containsKey("Gu Feng")) {
                Trait t = traitRepository.save(new Trait(null, "Gu Feng", "", "2,4,6"));
                traitMap.put("Gu Feng", t);
            }
            if (!traitMap.containsKey("Windblessed")) {
                Trait t = traitRepository.save(new Trait(null, "Windblessed", "", "1"));
                traitMap.put("Windblessed", t);
            }
            if (!traitMap.containsKey("Prodigy")) {
                Trait t = traitRepository.save(new Trait(null, "Prodigy", "", "2,4,6"));
                traitMap.put("Prodigy", t);
            }
            if (!traitMap.containsKey("8-Bit")) {
                Trait t = traitRepository.save(new Trait(null, "8-Bit", "", "2,4,6"));
                traitMap.put("8-Bit", t);
            }
            if (!traitMap.containsKey("Hitmaker")) {
                Trait t = traitRepository.save(new Trait(null, "Hitmaker", "", "2,4,6"));
                traitMap.put("Hitmaker", t);
            }
            if (!traitMap.containsKey("Pentakill")) {
                Trait t = traitRepository.save(new Trait(null, "Pentakill", "", "3,5,7,10"));
                traitMap.put("Pentakill", t);
            }
            if (!traitMap.containsKey("Mariachi")) {
                Trait t = traitRepository.save(new Trait(null, "Mariachi", "", "1"));
                traitMap.put("Mariachi", t);
            }
            if (!traitMap.containsKey("Disco")) {
                Trait t = traitRepository.save(new Trait(null, "Disco", "", "3,4,5,6"));
                traitMap.put("Disco", t);
            }
            if (!traitMap.containsKey("Frontman")) {
                Trait t = traitRepository.save(new Trait(null, "Frontman", "", "2,4,6,8"));
                traitMap.put("Frontman", t);
            }
            if (!traitMap.containsKey("Rock")) {
                Trait t = traitRepository.save(new Trait(null, "Rock", "", "2,4,6"));
                traitMap.put("Rock", t);
            }
            if (!traitMap.containsKey("Renegade")) {
                Trait t = traitRepository.save(new Trait(null, "Renegade", "", "2,4,6"));
                traitMap.put("Renegade", t);
            }
            if (!traitMap.containsKey("R&B")) {
                Trait t = traitRepository.save(new Trait(null, "R&B", "", "2"));
                traitMap.put("R&B", t);
            }
            if (!traitMap.containsKey("Beat Master")) {
                Trait t = traitRepository.save(new Trait(null, "Beat Master", "", "1"));
                traitMap.put("Beat Master", t);
            }
            if (!traitMap.containsKey("Beach Pop")) {
                Trait t = traitRepository.save(new Trait(null, "Beach Pop", "", "2,4,6,8"));
                traitMap.put("Beach Pop", t);
            }
            if (!traitMap.containsKey("Encore")) {
                Trait t = traitRepository.save(new Trait(null, "Encore", "", "2,4,6"));
                traitMap.put("Encore", t);
            }
            if (!traitMap.containsKey("Hyperpop")) {
                Trait t = traitRepository.save(new Trait(null, "Hyperpop", "", "1,2,3,4"));
                traitMap.put("Hyperpop", t);
            }
            if (!traitMap.containsKey("Hype Man")) {
                Trait t = traitRepository.save(new Trait(null, "Hype Man", "", "1"));
                traitMap.put("Hype Man", t);
            }
            if (!traitMap.containsKey("Tango")) {
                Trait t = traitRepository.save(new Trait(null, "Tango", "", "1,2"));
                traitMap.put("Tango", t);
            }
            if (!traitMap.containsKey("Trickshot")) {
                Trait t = traitRepository.save(new Trait(null, "Trickshot", "", "2,4"));
                traitMap.put("Trickshot", t);
            }
            if (!traitMap.containsKey("EDM")) {
                Trait t = traitRepository.save(new Trait(null, "EDM", "", "2,3,4,5"));
                traitMap.put("EDM", t);
            }
            if (!traitMap.containsKey("Juggernaut")) {
                Trait t = traitRepository.save(new Trait(null, "Juggernaut", "", "2,4,6"));
                traitMap.put("Juggernaut", t);
            }
            if (!traitMap.containsKey("Classical")) {
                Trait t = traitRepository.save(new Trait(null, "Classical", "", "2,4,6,8"));
                traitMap.put("Classical", t);
            }
            if (!traitMap.containsKey("Arcanist")) {
                Trait t = traitRepository.save(new Trait(null, "Arcanist", "", "2,4,6,8"));
                traitMap.put("Arcanist", t);
            }
            if (!traitMap.containsKey("Goth")) {
                Trait t = traitRepository.save(new Trait(null, "Goth", "", "1,2,4"));
                traitMap.put("Goth", t);
            }
            if (!traitMap.containsKey("Swiftstriker")) {
                Trait t = traitRepository.save(new Trait(null, "Swiftstriker", "", "2,4,6"));
                traitMap.put("Swiftstriker", t);
            }
            if (!traitMap.containsKey("Country")) {
                Trait t = traitRepository.save(new Trait(null, "Country", "", "1,3,5,7"));
                traitMap.put("Country", t);
            }
            if (!traitMap.containsKey("Synthwave")) {
                Trait t = traitRepository.save(new Trait(null, "Synthwave", "", "1,2,4"));
                traitMap.put("Synthwave", t);
            }
            if (!traitMap.containsKey("Bodyguard")) {
                Trait t = traitRepository.save(new Trait(null, "Bodyguard", "", "2,4,6,8"));
                traitMap.put("Bodyguard", t);
            }
            if (!traitMap.containsKey("True Damage")) {
                Trait t = traitRepository.save(new Trait(null, "True Damage", "", "2,4,6,9"));
                traitMap.put("True Damage", t);
            }
            if (!traitMap.containsKey("Illbeats")) {
                Trait t = traitRepository.save(new Trait(null, "Illbeats", "", "2,4,6"));
                traitMap.put("Illbeats", t);
            }
            if (!traitMap.containsKey("Emo")) {
                Trait t = traitRepository.save(new Trait(null, "Emo", "", "2,4,6"));
                traitMap.put("Emo", t);
            }
            if (!traitMap.containsKey("Composer")) {
                Trait t = traitRepository.save(new Trait(null, "Composer", "", "1"));
                traitMap.put("Composer", t);
            }
            if (!traitMap.containsKey("Indie")) {
                Trait t = traitRepository.save(new Trait(null, "Indie", "", "1"));
                traitMap.put("Indie", t);
            }

            // 3. Lưu Tướng
            saveChampion("Baron Nashor", 7, "images/champions/baron_nashor.png", List.of(traitMap.get("One Monster Band")), traitMap);
            saveChampion("Rakan", 7, "images/champions/rakan.png", List.of(traitMap.get("Boy Band"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Smeech", 7, "images/champions/smeech.png", List.of(traitMap.get("Jazz"), traitMap.get("Slayer")), traitMap);
            saveChampion("Sona", 7, "images/champions/sona.png", List.of(traitMap.get("Producer"), traitMap.get("Collab")), traitMap);
            saveChampion("Akali", 5, "images/champions/akali.png", List.of(traitMap.get("K/DA")), traitMap);
            saveChampion("Aphelios", 5, "images/champions/aphelios.png", List.of(traitMap.get("Heartsteel")), traitMap);
            saveChampion("Dr. Mundo", 5, "images/champions/dr._mundo.png", List.of(traitMap.get("Record Mogul"), traitMap.get("Manager")), traitMap);
            saveChampion("Gwen", 5, "images/champions/gwen.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Melodic Heart")), traitMap);
            saveChampion("Janna", 5, "images/champions/janna.png", List.of(traitMap.get("Gu Feng"), traitMap.get("Windblessed"), traitMap.get("Prodigy")), traitMap);
            saveChampion("Lee Sin", 5, "images/champions/lee_sin.png", List.of(traitMap.get("Gu Feng")), traitMap);
            saveChampion("Miss Fortune", 5, "images/champions/miss_fortune.png", List.of(traitMap.get("8-Bit"), traitMap.get("Hitmaker")), traitMap);
            saveChampion("Mordekaiser", 5, "images/champions/mordekaiser.png", List.of(traitMap.get("Pentakill")), traitMap);
            saveChampion("Nidalee", 5, "images/champions/nidalee.png", List.of(traitMap.get("Mariachi"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Nunu & Willump", 5, "images/champions/nunu_and_willump.png", List.of(traitMap.get("Disco"), traitMap.get("Frontman")), traitMap);
            saveChampion("Pyke", 5, "images/champions/pyke.png", List.of(traitMap.get("Rock"), traitMap.get("Renegade")), traitMap);
            saveChampion("Rell", 5, "images/champions/rell.png", List.of(traitMap.get("R&B"), traitMap.get("Beat Master")), traitMap);
            saveChampion("Taliyah", 5, "images/champions/taliyah.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Encore")), traitMap);
            saveChampion("Teemo", 5, "images/champions/teemo.png", List.of(traitMap.get("Hyperpop"), traitMap.get("Hype Man")), traitMap);
            saveChampion("Twisted Fate", 5, "images/champions/twisted_fate.png", List.of(traitMap.get("Tango"), traitMap.get("Trickshot")), traitMap);
            saveChampion("Vi", 5, "images/champions/vi.png", List.of(traitMap.get("EDM"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Vladimir", 5, "images/champions/vladimir.png", List.of(traitMap.get("Classical"), traitMap.get("Arcanist")), traitMap);
            saveChampion("Zeri", 5, "images/champions/zeri.png", List.of(traitMap.get("Goth"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Ahri", 4, "images/champions/ahri.png", List.of(traitMap.get("K/DA"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Alistar", 4, "images/champions/alistar.png", List.of(traitMap.get("Country")), traitMap);
            saveChampion("Alune", 4, "images/champions/alune.png", List.of(traitMap.get("Heartsteel"), traitMap.get("Manager"), traitMap.get("Prodigy")), traitMap);
            saveChampion("Aurora", 4, "images/champions/aurora.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Renegade")), traitMap);
            saveChampion("Garen", 4, "images/champions/garen.png", List.of(traitMap.get("Synthwave"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Graves", 4, "images/champions/graves.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Renegade")), traitMap);
            saveChampion("Jhin", 4, "images/champions/jhin.png", List.of(traitMap.get("Classical"), traitMap.get("Encore")), traitMap);
            saveChampion("Jinx", 4, "images/champions/jinx.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Hitmaker")), traitMap);
            saveChampion("Kayle", 4, "images/champions/kayle.png", List.of(traitMap.get("Pentakill"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Leona", 4, "images/champions/leona.png", List.of(traitMap.get("K/DA"), traitMap.get("Bodyguard"), traitMap.get("Manager")), traitMap);
            saveChampion("Locke", 4, "images/champions/locke.png", List.of(traitMap.get("Rock"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Mel", 4, "images/champions/mel.png", List.of(traitMap.get("R&B"), traitMap.get("Arcanist")), traitMap);
            saveChampion("Shyvana", 4, "images/champions/shyvana.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Frontman")), traitMap);
            saveChampion("Thresh", 4, "images/champions/thresh.png", List.of(traitMap.get("Classical"), traitMap.get("Frontman")), traitMap);
            saveChampion("Vayne", 4, "images/champions/vayne.png", List.of(traitMap.get("Rock"), traitMap.get("Trickshot")), traitMap);
            saveChampion("Wukong", 4, "images/champions/wukong.png", List.of(traitMap.get("Gu Feng")), traitMap);
            saveChampion("Xayah", 4, "images/champions/xayah.png", List.of(traitMap.get("Gu Feng"), traitMap.get("Hitmaker")), traitMap);
            saveChampion("Yasuo", 4, "images/champions/yasuo.png", List.of(traitMap.get("True Damage"), traitMap.get("Slayer")), traitMap);
            saveChampion("Yone", 4, "images/champions/yone.png", List.of(traitMap.get("Heartsteel"), traitMap.get("Slayer")), traitMap);
            saveChampion("Yorick", 4, "images/champions/yorick.png", List.of(traitMap.get("Pentakill"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Yuumi", 4, "images/champions/yuumi.png", List.of(traitMap.get("Illbeats"), traitMap.get("Encore"), traitMap.get("Collab")), traitMap);
            saveChampion("Zac", 4, "images/champions/zac.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Amumu", 3, "images/champions/amumu.png", List.of(traitMap.get("Emo")), traitMap);
            saveChampion("Bard", 3, "images/champions/bard.png", List.of(traitMap.get("Jazz"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Braum", 3, "images/champions/braum.png", List.of(traitMap.get("Illbeats"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Briar", 3, "images/champions/briar.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Slayer"), traitMap.get("Collab")), traitMap);
            saveChampion("Draven", 3, "images/champions/draven.png", List.of(traitMap.get("Illbeats"), traitMap.get("Trickshot")), traitMap);
            saveChampion("Ekko", 3, "images/champions/ekko.png", List.of(traitMap.get("True Damage"), traitMap.get("Juggernaut"), traitMap.get("Prodigy")), traitMap);
            saveChampion("Evelynn", 3, "images/champions/evelynn.png", List.of(traitMap.get("K/DA"), traitMap.get("Renegade")), traitMap);
            saveChampion("Galio", 3, "images/champions/galio.png", List.of(traitMap.get("Jazz"), traitMap.get("Frontman")), traitMap);
            saveChampion("K'Sante", 3, "images/champions/ksante.png", List.of(traitMap.get("Heartsteel"), traitMap.get("Bodyguard")), traitMap);
            saveChampion("Kai'Sa", 3, "images/champions/kaisa.png", List.of(traitMap.get("K/DA"), traitMap.get("Trickshot")), traitMap);
            saveChampion("Malzahar", 3, "images/champions/malzahar.png", List.of(traitMap.get("Composer"), traitMap.get("Prodigy")), traitMap);
            saveChampion("Senna", 3, "images/champions/senna.png", List.of(traitMap.get("True Damage"), traitMap.get("Hitmaker")), traitMap);
            saveChampion("Swain", 3, "images/champions/swain.png", List.of(traitMap.get("Rock"), traitMap.get("Arcanist"), traitMap.get("Frontman")), traitMap);
            saveChampion("Syndra", 3, "images/champions/syndra.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Tibbers", 3, "images/champions/tibbers.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Bodyguard")), traitMap);
            saveChampion("Viego", 3, "images/champions/viego.png", List.of(traitMap.get("Pentakill"), traitMap.get("Choreographer"), traitMap.get("Slayer")), traitMap);
            saveChampion("Annie", 2, "images/champions/annie.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Arcanist"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Ashe", 2, "images/champions/ashe.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Camille", 2, "images/champions/camille.png", List.of(traitMap.get("Rock"), traitMap.get("Slayer")), traitMap);
            saveChampion("Ezreal", 2, "images/champions/ezreal.png", List.of(traitMap.get("Heartsteel"), traitMap.get("Encore")), traitMap);
            saveChampion("Gragas", 2, "images/champions/gragas.png", List.of(traitMap.get("K/DA"), traitMap.get("Juggernaut"), traitMap.get("Collab")), traitMap);
            saveChampion("Illaoi", 2, "images/champions/illaoi.png", List.of(traitMap.get("Illbeats"), traitMap.get("Frontman")), traitMap);
            saveChampion("Jax", 2, "images/champions/jax.png", List.of(traitMap.get("EDM"), traitMap.get("Bodyguard"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Karthus", 2, "images/champions/karthus.png", List.of(traitMap.get("Pentakill"), traitMap.get("Arcanist"), traitMap.get("Collab")), traitMap);
            saveChampion("Lucian", 2, "images/champions/lucian.png", List.of(traitMap.get("Jazz"), traitMap.get("Hitmaker"), traitMap.get("Encore")), traitMap);
            saveChampion("Lulu", 2, "images/champions/lulu.png", List.of(traitMap.get("Hyperpop"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Lux", 2, "images/champions/lux.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Prodigy")), traitMap);
            saveChampion("Nasus", 2, "images/champions/nasus.png", List.of(traitMap.get("Classical"), traitMap.get("Bodyguard")), traitMap);
            saveChampion("Qiyana", 2, "images/champions/qiyana.png", List.of(traitMap.get("True Damage"), traitMap.get("Renegade")), traitMap);
            saveChampion("Renata Glasc", 2, "images/champions/renata_glasc.png", List.of(traitMap.get("Classical"), traitMap.get("Choreographer")), traitMap);
            saveChampion("Renekton", 2, "images/champions/renekton.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Frontman")), traitMap);
            saveChampion("Samira", 2, "images/champions/samira.png", List.of(traitMap.get("Classical"), traitMap.get("Renegade"), traitMap.get("Trickshot")), traitMap);
            saveChampion("Seraphine", 2, "images/champions/seraphine.png", List.of(traitMap.get("Indie")), traitMap);
            saveChampion("Tristana", 2, "images/champions/tristana.png", List.of(traitMap.get("Hyperpop"), traitMap.get("Hitmaker")), traitMap);
            saveChampion("Elise", 1, "images/champions/elise.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Frontman")), traitMap);
            saveChampion("Gnar", 1, "images/champions/gnar.png", List.of(traitMap.get("Pentakill"), traitMap.get("Trickshot")), traitMap);
            saveChampion("Katarina", 1, "images/champions/katarina.png", List.of(traitMap.get("Classical"), traitMap.get("Slayer")), traitMap);
            saveChampion("Kayn", 1, "images/champions/kayn.png", List.of(traitMap.get("Heartsteel"), traitMap.get("Slayer")), traitMap);
            saveChampion("Kennen", 1, "images/champions/kennen.png", List.of(traitMap.get("True Damage"), traitMap.get("Bodyguard")), traitMap);
            saveChampion("Kobuko", 1, "images/champions/kobuko.png", List.of(traitMap.get("Hyperpop"), traitMap.get("Frontman")), traitMap);
            saveChampion("Lillia", 1, "images/champions/lillia.png", List.of(traitMap.get("K/DA"), traitMap.get("Bodyguard")), traitMap);
            saveChampion("Neeko", 1, "images/champions/neeko.png", List.of(traitMap.get("K/DA"), traitMap.get("Encore"), traitMap.get("Prodigy")), traitMap);
            saveChampion("Olaf", 1, "images/champions/olaf.png", List.of(traitMap.get("Pentakill"), traitMap.get("Rock"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Sett", 1, "images/champions/sett.png", List.of(traitMap.get("Heartsteel"), traitMap.get("Frontman"), traitMap.get("Collab")), traitMap);
            saveChampion("Taric", 1, "images/champions/taric.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Juggernaut")), traitMap);
            saveChampion("Varus", 1, "images/champions/varus.png", List.of(traitMap.get("Rock"), traitMap.get("Encore")), traitMap);
            saveChampion("Yunara", 1, "images/champions/yunara.png", List.of(traitMap.get("Ionic Spark"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Ziggs", 1, "images/champions/ziggs.png", List.of(traitMap.get("Hyperpop"), traitMap.get("Arcanist"), traitMap.get("Swiftstriker")), traitMap);
            saveChampion("Zoe", 1, "images/champions/zoe.png", List.of(traitMap.get("Beach Pop"), traitMap.get("Arcanist")), traitMap);

            log.info(">>> Nạp thành công {} Tướng, {} Tộc/Hệ, {} Trang bị!",
                    championRepository.count(), traitRepository.count(), itemRepository.count());
        }
    }

    private void saveChampion(String name, Integer cost, String avatarUrl, List<Trait> traits, Map<String, Trait> traitMap) {
        Optional<Champion> existing = championRepository.findByName(name);
        List<Trait> nonNullTraits = new ArrayList<>();
        for (Trait t : traits) {
            if (t != null) nonNullTraits.add(t);
        }
        if (existing.isPresent()) {
            Champion c = existing.get();
            c.setCost(cost);
            c.setAvatarUrl(avatarUrl);
            c.setTraits(nonNullTraits);
            championRepository.save(c);
        } else {
            championRepository.save(new Champion(null, name, cost, avatarUrl, nonNullTraits));
        }
    }
}

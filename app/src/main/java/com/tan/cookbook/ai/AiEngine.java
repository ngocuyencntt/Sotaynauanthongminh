package com.tan.cookbook.ai;

import java.util.*;

public class AiEngine {

    public static String respond(String userInput) {
        String lower = userInput.toLowerCase().trim();
        if (lower.contains("hôm nay ăn gì") || lower.contains("hôm nay nên ăn")
                || lower.contains("ăn gì hôm nay") || lower.contains("không biết ăn gì")) {
            return getTodaySuggestion();
        }
        if (lower.contains("thịt gà") || lower.contains("còn gà") || lower.contains("có gà")) {
            return "🍗 Với thịt gà, bạn có thể nấu:\n\n"
                    + "1. **Gà hấp gừng** — Giữ nguyên vị ngon, 55 phút\n"
                    + "2. **Gà kho gừng** — Đậm đà, ăn với cơm rất ngon\n"
                    + "3. **Gà xào sả ớt** — Cay thơm, 20 phút\n"
                    + "4. **Cháo gà** — Ấm bụng, dễ tiêu\n"
                    + "5. **Súp gà rau củ** — Thanh nhẹ, bổ dưỡng\n\n"
                    + "Bạn muốn tôi hướng dẫn chi tiết món nào không? 😊";
        }
        if (lower.contains("sinh viên") || lower.contains("dễ làm") || lower.contains("đơn giản")
                || lower.contains("nhanh") || lower.contains("ít tiền")) {
            return getStudentMeals();
        }
        if (lower.contains("nguyên liệu") || lower.contains("có sẵn") || lower.contains("tủ lạnh")
                || lower.contains("còn") && lower.length() < 50) {
            return getSuggestFromIngredients(lower);
        }
        if (lower.contains("dị ứng") || lower.contains("không ăn được") || lower.contains("kiêng")) {
            return handleAllergy(lower);
        }
        if (lower.contains("phở")) return detailPho();
        if (lower.contains("bún bò")) return detailBunBo();
        if (lower.contains("canh chua")) return detailCanhChua();
        if (lower.contains("cơm chiên") || lower.contains("cơm rang")) return detailComChien();
        if (lower.contains("gà kho") || lower.contains("gà hấp")) return detailGa();
        if (lower.contains("xin chào") || lower.contains("hello") || lower.contains("hi")) {
            return "Xin chào! 👨‍🍳 Tôi là AI Đầu bếp Tan.\n\n"
                    + "Tôi có thể giúp bạn:\n"
                    + "• 🤔 Gợi ý 'Hôm nay ăn gì?'\n"
                    + "• 🥬 Nấu gì với nguyên liệu có sẵn\n"
                    + "• 🎓 Món ngon cho sinh viên\n"
                    + "• ⚠️ Thay thế nguyên liệu dị ứng\n"
                    + "• 📖 Hướng dẫn từng bước chi tiết\n\n"
                    + "Bạn cần gì hôm nay? 😊";
        }

        if (lower.contains("chay") || lower.contains("không thịt") || lower.contains("thuần chay")) {
            return getVegetarianSuggestions();
        }
        if (lower.contains("calories") || lower.contains("calo") || lower.contains("ăn kiêng")
                || lower.contains("giảm cân") || lower.contains("giảm béo")) {
            return getDietSuggestions();
        }
        if (lower.contains("tráng miệng") || lower.contains("bánh") || lower.contains("chè")
                || lower.contains("ngọt") || lower.contains("dessert")) {
            return getDessertSuggestions();
        }
        if (lower.contains("nhanh") || lower.contains("15 phút") || lower.contains("30 phút")) {
            return getQuickMeals();
        }

        if (lower.contains("bảo quản") || lower.contains("để được bao lâu") || lower.contains("tủ lạnh")) {
            return getFoodStorage();
        }

        if (lower.contains("cảm ơn") || lower.contains("thank")) {
            return "Không có gì! 😄 Chúc bạn nấu ăn ngon miệng! 🍽️\nNếu cần gợi ý thêm cứ hỏi tôi nhé!";
        }

        if (!isFoodRelated(lower)) {
            return "😅 Tôi chỉ có thể tư vấn về ẩm thực và nấu ăn thôi!\n\n"
                    + "Bạn có thể hỏi tôi:\n"
                    + "• 'Hôm nay ăn gì?'\n"
                    + "• 'Còn thịt gà thì nấu gì?'\n"
                    + "• 'Món nào dễ cho sinh viên?'\n"
                    + "• 'Tôi dị ứng tôm thì ăn gì thay thế?'";
        }

        return getGenericFoodAdvice(lower);
    }

    private static String getVegetarianSuggestions() {
        return "🌿 Gợi ý món chay ngon từ Tan Cookbook:\n\n"
                + "**Nhẹ & Bổ dưỡng:**\n"
                + "• 🌱 Bánh chưng chay — Đặc trưng ngày lễ\n"
                + "• 🍵 Chè ba màu — Mát lạnh, ít calo\n"
                + "• 🥬 Rau muống xào tỏi — Siêu nhanh, 10 phút\n\n"
                + "**No bụng:**\n"
                + "• 🍳 Cơm chiên rau củ — Biến tấu cơm chiên không trứng\n"
                + "• 🥘 Đậu hũ sốt cà chua — Giàu protein thực vật\n"
                + "• 🍲 Canh rau củ nấu nấm — Thanh mát\n\n"
                + "Bạn muốn tôi hướng dẫn chi tiết món nào? 😊";
    }

    private static String getDietSuggestions() {
        return "🥗 Món ăn ít calo, phù hợp ăn kiêng:\n\n"
                + "**Dưới 200 calo/phần:**\n"
                + "• 🥬 Canh rau củ hầm — ~80 calo\n"
                + "• 🌿 Rau muống xào tỏi — ~120 calo\n"
                + "• 🍵 Gà hấp gừng (không da) — ~180 calo\n\n"
                + "**200-300 calo:**\n"
                + "• 🐟 Canh chua cá — ~190 calo\n"
                + "• 🍲 Chè ba màu (ít đường) — ~200 calo\n\n"
                + "**Mẹo ăn kiêng thông minh:**\n"
                + "• Ưu tiên hấp, luộc, canh thay vì xào chiên\n"
                + "• Ăn nhiều rau trước bữa chính\n"
                + "• Hạn chế nước mắm, thay bằng chanh\n\n"
                + "Tìm món phù hợp hơn? Hãy cho tôi biết mục tiêu calo của bạn! 💪";
    }

    private static String getDessertSuggestions() {
        return "🍮 Tráng miệng & Món ngọt trong Tan Cookbook:\n\n"
                + "• 🍵 **Chè ba màu** — Đậu đỏ, đậu xanh, thạch dừa — 60 phút\n"
                + "• 🧁 **Chè sương sáo** — Mát lạnh, giải nhiệt — 30 phút\n"
                + "• 🎂 **Bánh chưng chay** — Truyền thống, ngọt nhẹ\n\n"
                + "**Gợi ý thêm:**\n"
                + "• Sương sáo mật ong — 15 phút\n"
                + "• Trái cây dầm — 10 phút, tươi mát\n"
                + "• Chè đậu phộng nước cốt dừa — 45 phút\n\n"
                + "Muốn tôi hướng dẫn làm tráng miệng nào? 😋";
    }

    private static String getQuickMeals() {
        return "⚡ Món nấu nhanh dưới 20 phút:\n\n"
                + "• 🍳 **Cơm chiên trứng** — 15 phút, chỉ cần cơm nguội\n"
                + "• 🌿 **Rau muống xào tỏi** — 10 phút\n"
                + "• 🥩 **Bò xào rau cải** — 20 phút\n"
                + "• 🍝 **Mì tôm nâng cấp** — 8 phút, thêm trứng + rau\n\n"
                + "**Mẹo tiết kiệm thời gian:**\n"
                + "• Chuẩn bị nguyên liệu trước (pre-prep)\n"
                + "• Giữ cơm nguội trong tủ lạnh để làm cơm chiên\n"
                + "• Rau đã rửa sẵn bảo quản trong hộp kín\n\n"
                + "Bạn đang có những nguyên liệu gì? Tôi sẽ gợi ý món nhanh nhất! ⏱";
    }

    private static String getFoodStorage() {
        return "🧊 Hướng dẫn bảo quản thực phẩm:\n\n"
                + "**Trong tủ lạnh (0-4°C):**\n"
                + "• Thịt tươi: 1-2 ngày\n"
                + "• Thịt đã nấu chín: 3-4 ngày\n"
                + "• Rau xanh: 3-5 ngày (gói giấy ẩm)\n"
                + "• Cơm đã nấu: 3-4 ngày\n\n"
                + "**Trong ngăn đá (-18°C):**\n"
                + "• Thịt sống: 3-6 tháng\n"
                + "• Hải sản: 2-3 tháng\n"
                + "• Bánh chưng: 2-3 tháng\n\n"
                + "**Lưu ý quan trọng:**\n"
                + "• Không để thức ăn ở nhiệt độ phòng quá 2 tiếng\n"
                + "• Đậy kín hộp để tránh vi khuẩn lây chéo\n"
                + "• Hâm nóng đúng cách trước khi ăn lại\n\n"
                + "Bạn cần tư vấn bảo quản món cụ thể nào không? 😊";
    }
    private static String getTodaySuggestion() {
        Calendar cal = Calendar.getInstance();
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        int hour = cal.get(Calendar.HOUR_OF_DAY);

        String timeGreet = hour < 10 ? "buổi sáng" : hour < 14 ? "buổi trưa" : "buổi tối";

        String[] suggestions = {
                "🍜 **Phở bò** — Ấm bụng, đủ chất cho cả ngày",
                "🍗 **Gà hấp gừng + canh rau** — Nhẹ nhàng, bổ dưỡng",
                "🥩 **Bò xào rau cải + cơm** — Nhanh gọn, ngon miệng",
                "🐟 **Canh chua cá + cơm trắng** — Thanh mát, dễ ăn",
                "🍲 **Bún bò Huế** — Đậm đà, thơm sả",
                "🍳 **Cơm chiên trứng** — Siêu nhanh, siêu ngon",
                "🌿 **Cơm chay đậu hũ** — Thanh đạm, tốt cho sức khỏe"
        };

        String pick = suggestions[dayOfWeek % suggestions.length];

        return "🌅 " + timeGreet.substring(0,1).toUpperCase() + timeGreet.substring(1)
                + " nay tôi gợi ý cho bạn:\n\n"
                + pick + "\n\n"
                + "Ngoài ra bạn cũng có thể thử:\n"
                + suggestions[(dayOfWeek + 1) % suggestions.length] + "\n"
                + suggestions[(dayOfWeek + 2) % suggestions.length] + "\n\n"
                + "Bạn muốn tôi hướng dẫn nấu món nào không? 👨‍🍳";
    }

    private static String getStudentMeals() {
        return "🎓 Món ngon, dễ làm và tiết kiệm cho sinh viên:\n\n"
                + "**⚡ Dưới 15 phút:**\n"
                + "• 🍳 Cơm chiên trứng — Chỉ cần cơm nguội + trứng\n"
                + "• 🍝 Mì tôm nâng cấp — Thêm trứng + rau là xong\n"
                + "• 🌿 Rau muống xào tỏi — 10 phút, cực kỳ dễ\n\n"
                + "**🕐 Dưới 30 phút:**\n"
                + "• 🥚 Trứng chiên cà chua — Ngon, rẻ, bổ dưỡng\n"
                + "• 🍖 Gà kho gừng — Kho nồi lớn ăn 2-3 ngày\n"
                + "• 🥘 Đậu hũ sốt cà chua — Chay, ngon, rẻ\n\n"
                + "**💡 Mẹo tiết kiệm:**\n"
                + "• Mua thực phẩm chợ buổi chiều — rẻ hơn 30%\n"
                + "• Kho nồi lớn chia nhiều bữa\n"
                + "• Trứng + rau xanh là combo kinh tế nhất\n\n"
                + "Muốn tôi hướng dẫn món cụ thể nào không? 😊";
    }

    private static String getSuggestFromIngredients(String text) {
        List<String> dishes = new ArrayList<>();
        if (text.contains("trứng")) dishes.add("🍳 Trứng chiên cà chua, cơm chiên trứng");
        if (text.contains("cà chua")) dishes.add("🍅 Canh cà chua, trứng sốt cà chua");
        if (text.contains("rau")) dishes.add("🌿 Rau xào tỏi, canh rau");
        if (text.contains("thịt heo") || text.contains("thịt lợn")) dishes.add("🥩 Thịt kho trứng, sườn xào chua ngọt");
        if (text.contains("cá")) dishes.add("🐟 Cá kho tộ, cá hấp gừng, canh chua cá");
        if (text.contains("tôm")) dishes.add("🦐 Tôm rang muối, tôm xào rau củ");
        if (text.contains("đậu hũ") || text.contains("đậu phụ")) dishes.add("🌱 Đậu hũ sốt cà chua, đậu hũ chiên");

        if (dishes.isEmpty()) {
            return "Bạn có thể liệt kê nguyên liệu bạn đang có không? Ví dụ:\n"
                    + "'Tôi có trứng, cà chua và hành'\n"
                    + "Tôi sẽ gợi ý món phù hợp nhất! 😊";
        }

        StringBuilder sb = new StringBuilder("🥬 Với nguyên liệu bạn có, tôi gợi ý:\n\n");
        for (String d : dishes) sb.append("• ").append(d).append("\n");
        sb.append("\nBạn muốn hướng dẫn chi tiết món nào? 👨‍🍳");
        return sb.toString();
    }

    private static String handleAllergy(String text) {
        if (text.contains("tôm") || text.contains("hải sản")) {
            return "⚠️ Dị ứng tôm/hải sản — Thay thế:\n\n"
                    + "• Canh chua: dùng **cá lóc** thay tôm\n"
                    + "• Mì xào hải sản: dùng **thịt gà** thay thế\n"
                    + "• Nước mắm: chọn loại **từ cá**, không có chiết xuất tôm\n"
                    + "• Bún bò: bỏ chả tôm, thêm **chả lụa heo**\n\n"
                    + "💡 Luôn đọc nhãn sản phẩm để kiểm tra thành phần!";
        }
        if (text.contains("gluten") || text.contains("lúa mì") || text.contains("bột mì")) {
            return "⚠️ Không dung nạp gluten — Thay thế:\n\n"
                    + "• Thay bột mì bằng **bột gạo hoặc bột năng**\n"
                    + "• Dùng **cơm** thay bánh mì, mì\n"
                    + "• Nước tương: chọn loại **không gluten**\n"
                    + "• Phở, bún, miến đều OK!\n\n"
                    + "💡 Các món hấp, luộc, xào với gia vị đơn giản đều an toàn!";
        }
        if (text.contains("sữa") || text.contains("lactose")) {
            return "⚠️ Không dung nạp lactose:\n\n"
                    + "• Thay sữa bò bằng **sữa đậu nành hoặc sữa dừa**\n"
                    + "• Bơ thay bằng **dầu dừa hoặc dầu ăn**\n"
                    + "• Kem: dùng **kem dừa** thay thế\n"
                    + "• Hầu hết món Việt đều không dùng sữa — an toàn!";
        }
        return "⚠️ Bạn cần tránh nguyên liệu nào cụ thể?\n\n"
                + "Ví dụ: 'Tôi dị ứng tôm' hoặc 'Tôi không ăn được gluten'\n"
                + "Tôi sẽ gợi ý cách thay thế phù hợp! 😊";
    }

    private static String detailPho() {
        return "📖 Hướng dẫn chi tiết Phở Bò:\n\n"
                + "**🔥 Bước 1 — Rang gia vị (5 phút)**\n"
                + "Rang khô quế, hồi, thảo quả trong chảo 2-3 phút. Lửa vừa, đảo liên tục tránh cháy.\n\n"
                + "**🧅 Bước 2 — Nướng hành gừng (5 phút)**\n"
                + "Nướng trực tiếp trên lửa cho cháy nhẹ bên ngoài — tạo màu và mùi thơm đặc trưng.\n\n"
                + "**🦴 Bước 3 — Chần xương (5 phút)**\n"
                + "Chần xương bò qua nước sôi loại bỏ tạp chất và mùi hôi.\n\n"
                + "**🍲 Bước 4 — Ninh nước dùng (90 phút)**\n"
                + "Đun sôi rồi hạ lửa liu riu. Cho gia vị, hành, gừng vào. Vớt bọt thường xuyên.\n\n"
                + "**🧂 Bước 5 — Nêm nếm**\n"
                + "Nước mắm + đường phèn. Vị phải thanh, ngọt tự nhiên — không quá mặn.\n\n"
                + "**🍜 Bước 6 — Hoàn thiện**\n"
                + "Trụng bánh phở, xếp thịt bò tái, chan nước dùng sôi. Ăn ngay!\n\n"
                + "💡 Bí quyết: Nước dùng ngon phụ thuộc vào thời gian ninh — càng lâu càng ngọt!";
    }

    private static String detailBunBo() {
        return "📖 Hướng dẫn Bún Bò Huế:\n\n"
                + "**🔑 Nguyên liệu cốt lõi:** Mắm ruốc Huế + Sả + Dầu màu điều\n\n"
                + "**Bước 1:** Chần xương và thịt bắp bò, rửa sạch.\n"
                + "**Bước 2:** Ninh xương với sả đập dập 90 phút.\n"
                + "**Bước 3:** Phi thơm hành tím, cho mắm ruốc và dầu màu điều vào xào 2 phút.\n"
                + "**Bước 4:** Đổ hỗn hợp mắm ruốc vào nồi nước dùng, nêm gia vị.\n"
                + "**Bước 5:** Thái thịt và chả Huế, trụng bún, chan nước dùng nóng.\n\n"
                + "💡 Bí quyết: Mắm ruốc phải phi thơm trước mới không bị tanh!";
    }

    private static String detailCanhChua() {
        return "📖 Hướng dẫn Canh Chua Cá:\n\n"
                + "**Bước 1:** Cá làm sạch, cắt khúc, chà muối để khử tanh.\n"
                + "**Bước 2:** Phi thơm hành tỏi, xào cà chua cho mềm và ra màu.\n"
                + "**Bước 3:** Đổ nước, cho me chua đã lọc vào, đun sôi.\n"
                + "**Bước 4:** Cho cá vào nấu 8-10 phút — đừng đun quá lâu cá sẽ nát.\n"
                + "**Bước 5:** Nêm nước mắm, đường cho chua ngọt hài hòa.\n"
                + "**Bước 6:** Cho rau muống, giá vào, tắt bếp ngay khi rau vừa tái.\n\n"
                + "💡 Bí quyết: Rau phải bỏ vào sau cùng và tắt bếp ngay — giữ màu xanh đẹp!";
    }

    private static String detailComChien() {
        return "📖 Hướng dẫn Cơm Chiên Trứng:\n\n"
                + "**Nguyên liệu:** Cơm nguội (quan trọng!) + trứng + tỏi + hành lá\n\n"
                + "**Bước 1:** Đánh tan trứng với muối và tiêu.\n"
                + "**Bước 2:** Phi vàng tỏi với dầu nóng già trên lửa lớn.\n"
                + "**Bước 3:** Đổ trứng vào, đảo nhanh cho tơi vụn.\n"
                + "**Bước 4:** Cho cơm vào, đập tơi, đảo liên tục 3-4 phút.\n"
                + "**Bước 5:** Nêm nước tương, rắc hành lá. Ăn nóng!\n\n"
                + "💡 Bí quyết: Cơm nguội để qua đêm trong tủ lạnh sẽ cho hạt cơm tơi và ngon nhất!";
    }

    private static String detailGa() {
        return "📖 Hướng dẫn Gà Kho Gừng:\n\n"
                + "**Bước 1:** Gà chặt miếng, ướp nước mắm + đường + tiêu 20 phút.\n"
                + "**Bước 2:** Phi thơm hành tỏi và gừng sợi.\n"
                + "**Bước 3:** Cho gà vào xào vàng đều các mặt — lửa lớn.\n"
                + "**Bước 4:** Đổ nước dừa tươi vào xâm xấp thịt.\n"
                + "**Bước 5:** Kho liu riu 25-30 phút cho thịt mềm và nước cạn sền sệt.\n"
                + "**Bước 6:** Nêm lại, rắc tiêu và hành lá.\n\n"
                + "💡 Bí quyết: Dùng nước dừa tươi thay nước lọc — ngọt tự nhiên, màu đẹp hơn!";
    }

    private static String getGenericFoodAdvice(String text) {
        if (text.contains("calo") || text.contains("ăn kiêng") || text.contains("giảm cân")) {
            return "🥗 Gợi ý món ít calo:\n\n"
                    + "• 🌿 Rau muống xào tỏi — 80 calo\n"
                    + "• 🐟 Canh chua cá — 190 calo\n"
                    + "• 🍗 Gà hấp gừng — 260 calo\n"
                    + "• 🧋 Chè sương sáo — 160 calo\n\n"
                    + "💡 Hấp và luộc ít calo hơn chiên và xào nhiều!";
        }
        if (text.contains("bổ dưỡng") || text.contains("sức khỏe") || text.contains("dinh dưỡng")) {
            return "💪 Món ăn bổ dưỡng:\n\n"
                    + "• 🦴 Phở bò — Giàu protein và khoáng chất\n"
                    + "• 🌿 Rau xanh xào — Vitamin và chất xơ\n"
                    + "• 🐟 Cá hấp/kho — Omega-3 tốt cho não\n"
                    + "• 🥚 Trứng — Protein hoàn chỉnh, rẻ tiền\n\n"
                    + "Ăn đa dạng màu sắc trong bữa ăn là cách đơn giản nhất để cân bằng dinh dưỡng!";
        }
        return "Bạn cần thêm gợi ý về món ăn không?\n\n"
                + "Thử hỏi tôi:\n"
                + "• 'Hôm nay ăn gì?'\n"
                + "• 'Còn thịt gà thì nấu gì?'\n"
                + "• 'Món nào dễ cho sinh viên?'\n"
                + "• 'Tôi dị ứng tôm thì ăn gì?' 😊";
    }

    private static boolean isFoodRelated(String text) {
        String[] foodKeywords = {"ăn", "nấu", "món", "cơm", "bún", "phở", "canh", "xào",
                "chiên", "hấp", "luộc", "kho", "thịt", "cá", "gà", "rau", "trứng", "đậu",
                "gạo", "bột", "gia vị", "muối", "đường", "nước mắm", "dầu", "tỏi", "hành",
                "chay", "mặn", "ngọt", "chua", "cay", "dinh dưỡng", "calo", "bổ", "tươi",
                "sống", "chín", "ngon", "dở", "thơm", "recipe", "food", "cook", "eat"};
        for (String kw : foodKeywords) {
            if (text.contains(kw)) return true;
        }
        return false;
    }
}
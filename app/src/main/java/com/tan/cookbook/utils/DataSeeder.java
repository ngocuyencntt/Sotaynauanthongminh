package com.tan.cookbook.utils;

import com.tan.cookbook.database.AppDatabase;
import com.tan.cookbook.models.Recipe;
import java.util.Arrays;

public class DataSeeder {
    public static void seed(AppDatabase db) {

        if (!db.recipeDao().getAllRecipesSync().isEmpty()) return;

        db.recipeDao().insert(makePho());
        db.recipeDao().insert(makeBanhChung());
        db.recipeDao().insert(makeCheBaMau());
        db.recipeDao().insert(makeCanhChua());
        db.recipeDao().insert(makeBoXao());
        db.recipeDao().insert(makeGaHap());
        db.recipeDao().insert(makeComChien());
        db.recipeDao().insert(makeBunBo());
        db.recipeDao().insert(makeGaKho());
        db.recipeDao().insert(makeRauXao());
        db.recipeDao().insert(makeCheSuong());
        db.recipeDao().insert(makeMiTom());
    }

    private static Recipe makePho() {
        Recipe r = new Recipe();
        r.setName("Phở Bò");
        r.setImageRes("img_pho");
        r.setCategory("mặn");
        r.setImageRes("img_pho");
        r.setCookTime("90 phút");
        r.setDifficulty("Trung bình");
        r.setServings(4);
        r.setCalories(420);
        r.setDescription("Phở bò truyền thống Hà Nội với nước dùng ninh từ xương bò thơm ngọt, bánh phở mềm và thịt bò tái.");
        r.setTotalRating(22.5f); r.setRatingCount(5);
        r.setFeatured(true); r.setSuggested(true);
        r.setIngredients(Arrays.asList(
                "500g xương bò ống",
                "300g thịt bò thái mỏng",
                "200g bánh phở tươi",
                "1 củ hành tây, 1 nhánh gừng lớn",
                "Quế, hồi, thảo quả, đinh hương",
                "Nước mắm, muối, đường phèn",
                "Hành lá, ngò gai, giá đỗ, chanh, ớt"
        ));
        r.setSteps(Arrays.asList(
                "Rang khô quế, hồi, thảo quả trong chảo 2-3 phút cho dậy mùi thơm.",
                "Nướng hành tây và gừng trực tiếp trên lửa cho cháy nhẹ, thơm ngọt.",
                "Chần xương bò qua nước sôi 5 phút để loại bỏ bọt và tạp chất, vớt ra rửa sạch.",
                "Cho xương vào nồi 3 lít nước lạnh, đun sôi rồi hạ lửa liu riu, vớt bọt liên tục.",
                "Sau 30 phút cho gia vị rang, hành và gừng nướng vào, tiếp tục đun 60 phút.",
                "Nêm nước mắm, đường phèn cho vừa khẩu vị, lọc nước dùng qua rây.",
                "Trụng bánh phở qua nước sôi, xếp vào tô cùng thịt bò thái mỏng.",
                "Chan nước dùng sôi vào tô, rắc hành lá, ngò gai. Ăn kèm giá đỗ, chanh, ớt."
        ));
        return r;
    }

    private static Recipe makeBanhChung() {
        Recipe r = new Recipe();
        r.setName("Bánh Chưng Chay");
        r.setImageRes("img_pho");
        r.setCategory("chay");
        r.setCookTime("480 phút");
        r.setDifficulty("Khó");
        r.setServings(8); r.setCalories(380);
        r.setDescription("Bánh chưng chay truyền thống với nhân đậu xanh béo ngậy, lá dong xanh tươi.");
        r.setImageRes("img_banhchung");
        r.setTotalRating(18f); r.setRatingCount(4);
        r.setFeatured(true); r.setSuggested(false);
        r.setIngredients(Arrays.asList("1kg gạo nếp ngon","300g đậu xanh không vỏ","Lá dong tươi, lạt buộc","Muối hạt, dầu ăn","Tiêu đen xay"));
        r.setSteps(Arrays.asList(
                "Vo gạo nếp, ngâm nước lạnh 8 tiếng cho nở. Vớt ra để ráo hoàn toàn, trộn 1 thìa muối.",
                "Đậu xanh ngâm 2 tiếng, vớt ráo, hấp chín mềm. Giã nhuyễn, nêm muối và tiêu.",
                "Lau sạch lá dong bằng khăn ẩm, cắt bỏ cuống. Chuẩn bị 4 lá cho mỗi bánh.",
                "Xếp lá theo hình vuông chồng nhau, xúc lớp gạo, nhân đậu xanh, lại lớp gạo.",
                "Gói chặt tay, buộc lạt đều 3 chiều để bánh không bị hở khi luộc.",
                "Xếp bánh vào nồi lớn, đổ nước ngập hết bánh, luộc liên tục 8-10 tiếng.",
                "Vớt bánh ra, ép nhẹ dưới vật nặng 2 tiếng cho ráo và chắc."
        ));
        return r;
    }

    private static Recipe makeCheBaMau() {
        Recipe r = new Recipe();
        r.setName("Chè Ba Màu");
        r.setEmoji("img_che");
        r.setCategory("ngọt");
        r.setCookTime("60 phút");
        r.setDifficulty("Dễ");
        r.setServings(4); r.setCalories(280);
        r.setDescription("Chè ba màu mát lạnh với đậu đỏ, đậu xanh và thạch, chan nước cốt dừa thơm béo.");
        r.setImageRes("img_che");
        r.setTotalRating(24f); r.setRatingCount(5);
        r.setFeatured(true); r.setSuggested(true);
        r.setIngredients(Arrays.asList("200g đậu đỏ","200g đậu xanh không vỏ","150g bột năng","Nước cốt dừa đặc","200g đường trắng","Đá bào, muối, vani"));
        r.setSteps(Arrays.asList(
                "Nấu đậu đỏ với 150g đường và một chút muối khoảng 40 phút cho mềm tan.",
                "Hấp đậu xanh 20 phút cho chín mềm, nêm 50g đường và chút muối, nghiền nhẹ.",
                "Pha bột năng với nước lạnh, đun trên lửa nhỏ liên tục khuấy cho đến khi đặc trong suốt.",
                "Nấu nước cốt dừa với chút muối và đường cho thơm, để ấm.",
                "Xếp từng lớp vào ly: đậu đỏ → thạch bột năng → đậu xanh.",
                "Rưới nước cốt dừa lên trên, thêm đá bào. Thưởng thức lạnh."
        ));
        return r;
    }

    private static Recipe makeCanhChua() {
        Recipe r = new Recipe();
        r.setName("Canh Chua Cá");
        r.setEmoji("img_canhchua");
        r.setCategory("canh");
        r.setCookTime("35 phút");
        r.setDifficulty("Dễ");
        r.setServings(3); r.setCalories(190);
        r.setDescription("Canh chua cá lóc chuẩn vị miền Nam, chua thanh từ me, ngọt tự nhiên từ cà chua và thơm ngò om.");
        r.setImageRes("img_canhchua");
        r.setTotalRating(20f); r.setRatingCount(4);
        r.setFeatured(true); r.setSuggested(true);
        r.setIngredients(Arrays.asList("400g cá lóc hoặc cá diêu hồng","2 trái cà chua chín","50g me chua hoặc cơm mẻ","Giá đỗ, rau muống, cà tím","2 củ hành tím, 3 tép tỏi","Nước mắm, đường, muối, dầu ăn","Ngò om, hành lá, ớt tươi"));
        r.setSteps(Arrays.asList(
                "Cá làm sạch, cắt khúc 3-4cm, chà muối nhẹ để khử mùi tanh, rửa sạch lại.",
                "Phi thơm hành tím và tỏi băm với dầu nóng già trong nồi.",
                "Cho cà chua cắt múi vào xào mềm, tiết ra màu đỏ hấp dẫn.",
                "Đổ 1 lít nước vào nồi, cho me chua đã lọc lấy nước, đun sôi.",
                "Thả cá vào nồi, nấu trên lửa vừa 8-10 phút cho cá chín mà không nát.",
                "Nêm nước mắm, đường cho vị chua ngọt hài hòa. Cho rau muống và giá đỗ vào.",
                "Tắt bếp ngay khi rau vừa tái. Rắc ngò om, hành lá. Ăn nóng với cơm."
        ));
        return r;
    }

    private static Recipe makeBoXao() {
        Recipe r = new Recipe();
        r.setName("Bò Xào Rau Cải");
        r.setEmoji("img_boxao");
        r.setCategory("xào");
        r.setCookTime("20 phút");
        r.setDifficulty("Dễ");
        r.setServings(2); r.setCalories(310);
        r.setDescription("Bò xào rau cải giòn ngon, thơm mùi tỏi gừng, nhanh gọn cho bữa cơm gia đình.");
        r.setImageRes("img_boxao");
        r.setTotalRating(17f); r.setRatingCount(4);
        r.setFeatured(false); r.setSuggested(true);
        r.setIngredients(Arrays.asList("300g thịt bò thăn mỏng","2 bó cải xanh tươi","4 tép tỏi, 1 nhánh gừng","2 thìa dầu hào","2 thìa nước tương","Tiêu đen, muối, dầu mè"));
        r.setSteps(Arrays.asList(
                "Bò thái mỏng chéo thớ, ướp với nước tương, dầu hào, tiêu và chút bột năng 15 phút.",
                "Đun dầu ăn thật nóng già trong chảo gang hoặc chảo chống dính.",
                "Phi thơm tỏi và gừng thái sợi đến khi vàng nhẹ, thơm.",
                "Xào bò trên lửa lớn nhất 1-2 phút, đảo nhanh tay cho bò tái đều, vớt ra.",
                "Trong chảo còn dầu, xào cải xanh với chút muối đến khi vừa héo, vẫn còn màu xanh.",
                "Cho bò trở lại, đảo đều cùng rau 30 giây. Rưới dầu mè lên trên, tắt bếp."
        ));
        return r;
    }

    private static Recipe makeGaHap() {
        Recipe r = new Recipe();
        r.setName("Gà Hấp Gừng");
        r.setEmoji("img_gahap");
        r.setCategory("hấp");
        r.setCookTime("55 phút");
        r.setDifficulty("Trung bình");
        r.setServings(4); r.setCalories(260);
        r.setDescription("Gà hấp gừng giữ nguyên vị ngọt tự nhiên, thịt mềm mọng nước, chấm nước mắm gừng cay nồng.");
        r.setImageRes("img_gahap");
        r.setTotalRating(19f); r.setRatingCount(4);
        r.setFeatured(true); r.setSuggested(true);
        r.setIngredients(Arrays.asList("1 con gà ta khoảng 1.2kg","50g gừng tươi","Hành lá, ngò rí","Muối hạt, tiêu xay","Nước mắm gừng pha sẵn","Dầu hào, dầu mè"));
        r.setSteps(Arrays.asList(
                "Gà làm sạch kỹ, chà toàn thân bằng muối và tiêu rồi rửa lại. Thấm khô.",
                "Gừng đập dập nhồi vào bụng gà, xếp hành lá xung quanh. Để ướp 15 phút.",
                "Đun sôi nước trong nồi hấp, xếp gà lên xửng, đậy kín nắp.",
                "Hấp trên lửa vừa 35-40 phút. Không mở nắp trong 25 phút đầu.",
                "Kiểm tra bằng cách xiên que vào đùi gà — nước chảy ra trong là chín.",
                "Để gà nghỉ 5 phút rồi chặt miếng vừa ăn, bày đĩa với gừng thái sợi.",
                "Pha nước chấm: nước mắm ngon + gừng băm + ớt + đường + nước cốt chanh."
        ));
        return r;
    }

    private static Recipe makeComChien() {
        Recipe r = new Recipe();
        r.setName("Cơm Chiên Trứng");
        r.setEmoji("img_comchien");
        r.setCategory("xào");
        r.setCookTime("15 phút");
        r.setDifficulty("Rất dễ");
        r.setServings(2); r.setCalories(350);
        r.setDescription("Cơm chiên trứng đơn giản, nhanh gọn — món tủ của sinh viên và người bận rộn.");
        r.setImageRes("img_comchien");
        r.setTotalRating(21f); r.setRatingCount(5);
        r.setFeatured(false); r.setSuggested(true);
        r.setIngredients(Arrays.asList("2 bát cơm nguội","3 quả trứng gà","2 tép tỏi băm","Hành lá thái nhỏ","Nước tương, muối, tiêu","Dầu ăn"));
        r.setSteps(Arrays.asList(
                "Đánh tan trứng với chút muối và tiêu trong bát.",
                "Phi thơm tỏi với dầu ăn trên lửa lớn.",
                "Đổ trứng vào chảo, đảo nhanh cho trứng tơi vụn.",
                "Cho cơm vào, đập tơi bằng thìa gỗ, trộn đều với trứng.",
                "Xào liên tục trên lửa lớn 3-4 phút cho cơm tơi hạt.",
                "Nêm nước tương vừa ăn, rắc hành lá lên trên. Ăn nóng."
        ));
        return r;
    }

    private static Recipe makeBunBo() {
        Recipe r = new Recipe();
        r.setName("Bún Bò Huế");
        r.setEmoji("img_bunbo");
        r.setCategory("mặn");
        r.setCookTime("120 phút");
        r.setDifficulty("Khó");
        r.setServings(6); r.setCalories(480);
        r.setDescription("Bún bò Huế chuẩn vị với nước dùng đậm đà từ mắm ruốc, sả và ớt, thịt bò mềm tan.");
        r.setImageRes("img_bunbo");
        r.setTotalRating(23f); r.setRatingCount(5);
        r.setFeatured(true); r.setSuggested(false);
        r.setIngredients(Arrays.asList("500g xương heo","300g thịt bắp bò","200g chả Huế","4 cây sả đập dập","2 thìa mắm ruốc Huế","Bún tươi, rau sống","Ớt, hành tím, dầu màu điều"));
        r.setSteps(Arrays.asList(
                "Chần xương heo và thịt bắp bò qua nước sôi 5 phút, rửa sạch.",
                "Ninh xương với sả đập dập trong 90 phút trên lửa nhỏ.",
                "Phi thơm hành tím, cho mắm ruốc và dầu màu điều vào xào.",
                "Đổ hỗn hợp mắm ruốc vào nồi nước dùng, nêm gia vị vừa ăn.",
                "Thái thịt bắp bò và chả Huế thành lát vừa ăn.",
                "Trụng bún, xếp vào tô cùng thịt và chả, chan nước dùng nóng.",
                "Thêm hành lá, ớt tươi. Ăn kèm rau sống và chanh."
        ));
        return r;
    }

    private static Recipe makeGaKho() {
        Recipe r = new Recipe();
        r.setName("Gà Kho Gừng");
        r.setEmoji("img_gakho");
        r.setCategory("mặn");
        r.setCookTime("40 phút");
        r.setDifficulty("Dễ");
        r.setServings(3); r.setCalories(310);
        r.setDescription("Gà kho gừng đậm đà, ngọt mặn hài hòa — món ăn ấm bụng ngày mưa.");
        r.setImageRes("img_gakho");
        r.setTotalRating(16f); r.setRatingCount(4);
        r.setFeatured(false); r.setSuggested(true);
        r.setIngredients(Arrays.asList("600g thịt gà chặt miếng","50g gừng thái sợi","3 tép tỏi băm","Nước mắm, đường, tiêu","Hành tím, ớt","Nước dừa tươi (tùy chọn)"));
        r.setSteps(Arrays.asList(
                "Gà rửa sạch, chà muối và tiêu, ướp với nước mắm và đường 20 phút.",
                "Phi thơm hành tím, tỏi và gừng với dầu nóng.",
                "Cho gà vào xào vàng đều các mặt.",
                "Đổ nước dừa tươi vào xâm xấp thịt, đun sôi rồi hạ lửa.",
                "Kho liu riu 25-30 phút cho thịt mềm và nước cạn sền sệt.",
                "Nêm lại gia vị, rắc tiêu và hành lá lên trên. Dùng với cơm trắng."
        ));
        return r;
    }

    private static Recipe makeRauXao() {
        Recipe r = new Recipe();
        r.setName("Rau Muống Xào Tỏi");
        r.setEmoji("img_rauxao");
        r.setCategory("chay");
        r.setCookTime("10 phút");
        r.setDifficulty("Rất dễ");
        r.setServings(2); r.setCalories(80);
        r.setDescription("Rau muống xào tỏi giòn, xanh mướt — món ăn thanh đạm nhanh gọn nhất.");
        r.setImageRes("img_rauxao");
        r.setTotalRating(14f); r.setRatingCount(4);
        r.setFeatured(false); r.setSuggested(true);
        r.setIngredients(Arrays.asList("1 bó rau muống","5 tép tỏi băm","Dầu ăn, muối, nước mắm","Ớt tươi (tùy chọn)"));
        r.setSteps(Arrays.asList(
                "Rau muống nhặt sạch, cắt khúc 5-6cm, rửa sạch để ráo.",
                "Đun dầu thật nóng già trong chảo lớn.",
                "Cho tỏi vào phi vàng thơm.",
                "Cho rau vào xào nhanh tay trên lửa to nhất.",
                "Nêm muối và nước mắm vừa ăn, tắt bếp khi rau vừa chín tới, còn màu xanh đẹp."
        ));
        return r;
    }

    private static Recipe makeCheSuong() {
        Recipe r = new Recipe();
        r.setName("Chè Sương Sáo");
        r.setEmoji("img_chesuong");
        r.setCategory("ngọt");
        r.setCookTime("30 phút");
        r.setDifficulty("Dễ");
        r.setServings(4); r.setCalories(160);
        r.setDescription("Chè sương sáo mát lạnh, đen bóng, chan nước đường thốt nốt thơm và nước cốt dừa béo.");
        r.setImageRes("img_chesuong");
        r.setTotalRating(15f); r.setRatingCount(4);
        r.setFeatured(false); r.setSuggested(false);
        r.setIngredients(Arrays.asList("100g bột sương sáo","1 lít nước","200g đường thốt nốt","200ml nước cốt dừa","Muối, đá viên"));
        r.setSteps(Arrays.asList(
                "Hòa tan bột sương sáo với 1 lít nước lạnh, khuấy đều.",
                "Đun trên lửa nhỏ, khuấy liên tục đến khi sôi và đặc lại.",
                "Đổ ra khuôn, để nguội rồi cắt hạt lựu.",
                "Nấu đường thốt nốt với 200ml nước cho tan, để nguội.",
                "Xếp sương sáo vào ly, rưới nước đường và nước cốt dừa. Thêm đá."
        ));
        return r;
    }

    private static Recipe makeMiTom() {
        Recipe r = new Recipe();
        r.setName("Mì Tôm Trứng");
        r.setEmoji("img_mitom");
        r.setCategory("mặn");
        r.setCookTime("10 phút");
        r.setDifficulty("Rất dễ");
        r.setServings(1); r.setCalories(390);
        r.setDescription("Mì tôm trứng nâng cấp với rau xanh và hành phi — cứu đói sinh viên lúc nửa đêm.");
        r.setImageRes("img_mitom");
        r.setTotalRating(20f); r.setRatingCount(5);
        r.setFeatured(false); r.setSuggested(true);
        r.setIngredients(Arrays.asList("1 gói mì tôm","2 quả trứng","Rau cải hoặc rau muống","Hành phi sẵn","Chút dầu ăn","Gia vị gói mì"));
        r.setSteps(Arrays.asList(
                "Đun sôi 400ml nước trong nồi.",
                "Bẻ mì vào nồi, nấu 2 phút cho mì nở.",
                "Đập trứng vào, khuấy nhẹ hoặc để nguyên tùy thích.",
                "Cho rau vào đun thêm 1 phút.",
                "Nêm gói gia vị, tắt bếp. Rắc hành phi thêm ngon."
        ));
        return r;
    }
}
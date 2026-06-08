package com.example.chimatcha;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataSource {

    public static List<MatchaItem> getAllItems() {
        return new ArrayList<>(Arrays.asList(
                // Milk Based
                new MatchaItem("Matcha Milky", "Perpaduan klasik teh hijau matcha premium dengan susu segar murni yang lembut.", "Rp. 25.000", "Milk Based", R.drawable.featured_1, 4.8f),
                new MatchaItem("Matcha Latte", "Seduhan matcha pekat dengan susu steam dan foam lembut.", "Rp. 20.000", "Milk Based", R.drawable.featured_4, 4.9f),
                new MatchaItem("Matcha Float", "Segarnya es matcha latte dengan topping es krim vanilla.", "Rp. 28.000", "Milk Based",R.drawable.featured_3, 4.5f),
                new MatchaItem("Vanilla Bean Matcha", "Sensasi matcha creamy dengan harum ekstrak biji vanilla asli.", "Rp. 30.000", "Milk Based", R.drawable.beanmatch, 4.6f),
                new MatchaItem("Matcha Latte", "Seduhan matcha pekat dengan seduhan steam dan foam yang lembut.", "Rp. 30.000", "Milk Based", R.drawable.featured_2, 4.7f),


                // Coffee Matcha
                new MatchaItem("Dirty Matcha", "Pacuan intens espresso pekat, susu segar, dan matcha premium.", "Rp. 28.000", "Coffee Matcha", R.drawable.kopi_1, 4.6f),
                new MatchaItem("Matcha Espresso", "Gradasi cantik dari matcha, susu creamy, dan siraman espresso.", "Rp. 30.000", "Coffee Matcha", R.drawable.kopi_2, 4.5f),
                new MatchaItem("Cold Brew Matcha", "Kopi cold brew halus dengan sentuhan manis teh matcha.", "Rp. 32.000", "Coffee Matcha", R.drawable.kopi_3, 4.7f),
                new MatchaItem("Matcha Mocha", "Cokelat pekat, espresso, dan matcha menyatu dalam satu tegukan.", "Rp. 35.000", "Coffee Matcha", R.drawable.kopi_4, 4.4f),


                // Cake
                new MatchaItem("Matcha Mille Crepes", "Puluhan lapis crepes lembut dengan krim matcha manis.", "Rp. 32.000", "Cake", R.drawable.cake_1, 4.7f),
                new MatchaItem("Green Tea Cheesecake", "Cheesecake lembut dengan aroma matcha autentik yang kuat.", "Rp. 30.000", "Cake", R.drawable.cake_2, 4.9f),
                new MatchaItem("Matcha Lava Cake", "Cake hangat dengan isian lelehan cokelat matcha melimpah.", "Rp. 28.000", "Cake", R.drawable.cake_3, 4.8f),
                new MatchaItem("Matcha Roll Cake", "Bolu gulung ringan berisi krim matcha yang melimpah.", "Rp. 25.000", "Cake", R.drawable.cake_4, 4.6f),

                // Ice Cream
                // Ice Cream
                // Ice Cream
                new MatchaItem("Matcha Soft Serve", "Es krim lembut dengan rasa matcha Jepang autentik.", "Rp. 18.000", "Ice Cream", R.drawable.ice_1, 4.7f),
                new MatchaItem("Matcha Parfait", "Es krim matcha dengan lapisan mochi dan kacang merah.", "Rp. 35.000", "Ice Cream", R.drawable.ice_2, 4.8f),
                new MatchaItem("Matcha Monaka", "Sandwich es krim matcha dengan kulit renyah tradisional.", "Rp. 22.000", "Ice Cream", R.drawable.ice_3, 4.5f),
                new MatchaItem("Matcha Sundae", "Perpaduan es krim matcha, saus cokelat, dan topping kacang.", "Rp. 25.000", "Ice Cream", R.drawable.ice_4, 4.6f)
        ));
    }

    public static List<String> getCategories() {
        return new ArrayList<>(Arrays.asList("Milk Based", "Coffee Matcha", "Cake", "Ice Cream"));
    }

    public static List<BranchItem> getBranches() {
        return new ArrayList<>(Arrays.asList(
                new BranchItem("Chi Matcha - Grand Indonesia", "Jl. MH Thamrin", "10:00 - 22:00", R.drawable.b1),
                new BranchItem("Chi Matcha - Menteng Shop", "Jl. HOS Cokroaminoto", "09:00 - 21:00", R.drawable.b2),
                new BranchItem("Chi Matcha - Kemanggisan", "Jl. Kemanggisan", "09:00 - 21:00", R.drawable.b3),
                new BranchItem("Chi Matcha - Central Park", "Jl. Letjen S. Parman", "10:00 - 22:00", R.drawable.b4),
                new BranchItem("Chi Matcha - Senopati Hub", "Jl. Senopati No. 22", "09:00 - 21:00", R.drawable.b5),
                new BranchItem("Chi Matcha - Kemang Village", "Jl. Kemang Raya No. 1", "10:00 - 22:00", R.drawable.b6)
        ));
    }

    public static List<String> getIceLevels() {
        return new ArrayList<>(Arrays.asList("No Ice", "Less Ice", "Normal Ice", "Extra Ice", "Full Ice"));
    }

    public static List<String> getSweetLevels() {
        return new ArrayList<>(Arrays.asList("0% Sugar", "25% Sugar", "50% Sugar", "75% Sugar", "100% Sugar"));
    }
}

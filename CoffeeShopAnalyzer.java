public class CoffeeShopAnalyzer { // Pangalan ng Class
    public static void main(String[] args) { // Dine-declare para gumana ang program

        // Nag initialize ng Array para sa weekly sales
        int[] weeklySales = {120,145,155,180,210,195};

        // Nag initialize ng Array para sa days of week
        String[] daysofweek = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};

        System.out.println("--Daily Sales--");

        //For loop para isa-isang mag display ang weekly sales
        for (int i= 0; i< weeklySales.length; i++){

            //Para maprint ang days of week sales at weekly sales ng sunod-sunod
            System.out.println(daysofweek[i] + "sales: " + weeklySales[i]);

            int totalsales = 0;//Nag initialize ng variable para sa total sales

            for(int dailySale : weeklySales){ // for loop para makuha yung bawat sales sa Array
                totalsales += dailySale;// Nag add daily sales para makuha total sales

            }

            // kinukuha average sales gamit yung total sales at bilang ng weekly sales
            double averageSales = (double) totalsales / weeklySales.length;

            System.out.println("\n--Weekly Summary--");// Heading para sa weekly summary
            System.out.println("Total Sales: "+ totalsales + "cups" );// pinapakita ang sales ng buong week
            System.out.println("Average Daily Sales:" + averageSales + "cups");// pinapakita ang average ng daily sales

            int maxSales = weeklySales[0]; // Nag set ng unang variable para maging highest sales
            int minSales = weeklySales[0]; // Nag set ng unang variable para maging lowest sales
            String bestDay = daysofweek[0]; // Nag set ng variable para maging best day
            String worstDay = daysofweek[0]; // Nag set ng variable para maging initial worst day

            // Loop para i-check yung sales bawat araw simula sa second element
            for (int o = 1; o < weeklySales.length; o++) {

                //Checking kung mas mataas ang current sales sa highest sales
                if (weeklySales[o] > maxSales) {
                    maxSales = weeklySales[o]; // Papalitan ang maxSales kapag may mas mataas na sales
                    bestDay = daysofweek[o]; // I-a-update ang araw kung kailan pinakamataas ang sales
                }

                // Para ma-check kung mas mababa ang current sales sa lowest sales
                if (weeklySales[o] < minSales) {
                    minSales = weeklySales[o]; // Papalitan ang minSales kapag may mas mababang sales
                    worstDay = daysofweek[o]; // I-a-update ang araw kung kailan pinakamababa ang sales
                }
            }

            System.out.println("\n--Bests and Worsts--"); // Nagdi-display ng heading para sa best and worst sales
            System.out.println("Best day was " + bestDay + " with " + maxSales + " cups"); // Ipinapakita yung araw na may pinakamataas na sales
            System.out.println("Slowest day was " + worstDay + " with " + minSales + " cups."); // Ipinapakita yung araw na may pinakamababang sales
        }
    } // End ng main method
} // End ng class






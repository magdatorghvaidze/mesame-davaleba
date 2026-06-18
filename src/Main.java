import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        RestaurantMenu restaurantMenu = new RestaurantMenu();
        restaurantMenu.printMenuForCategory("სალათები");

        GeorgianCityGenerator georgianCityGenerator = new GeorgianCityGenerator();
        georgianCityGenerator.getRandomCity();
        System.out.println(georgianCityGenerator.getRandomCity());


        URLValidator urlValidator = new URLValidator();
        System.out.println(urlValidator.isValid("https://www.google.com/"));

        FilterWords filterWords = new FilterWords();
        filterWords.filteredNames();

        removeDigits("nj54yvb76");

        List<Product> products = new ArrayList<>();
        products.add(new Product("პური", 2));
        products.add(new Product("ზეთი", 3));
        products.add(new Product("შაქარი", 4));
        products.add(new Product("მარილი", 5));

        ProductSorter productSorter = new ProductSorter(products);
      


         









    }


    //pirveli davaleba
    static class RestaurantMenu {

        Map<String, List<String>> menu = new HashMap<>();

        RestaurantMenu() {
            menu.put("სალათები", List.of("ცეზარი"));
            menu.put("დესერტები", List.of("ეკლერი"));
            menu.put("პიცა", List.of("მარგარიტა"));
        }

        void printMenuForCategory(String category) {
            System.out.println(menu.get(category));
            
        }

    }

    //meore davaleba
    static class GeorgianCityGenerator {

        ArrayList<String> GeorgianCity = new ArrayList<>();

        GeorgianCityGenerator() {
            GeorgianCity.add("ქუთაისი-იმერეთი");
            GeorgianCity.add("თელავი-კახეთი");
            GeorgianCity.add("ბათუმი-აჭარა");
        }

        String getRandomCity() {
            Random random = new Random();
            int index = random.nextInt(GeorgianCity.size());
            return GeorgianCity.get(index);

        }

    }

    //meotxe davaleba

    static class URLValidator {
        boolean isValid(String url) {

            return (url.startsWith("http://") || url.startsWith("https://") && url.contains("."));

        }
    }


    //mexute davaleba

    public static class FilterWords {
        String[] names = {"მაგდა", "გიორგი", "ბაია", "დათო", "ია", "ერეკლე"};

        public void filteredNames() {
            for (String name : names) {
                char first = name.charAt(0);
                if (first != 'ა' && first != 'ე' && first != 'ი' && first != 'ო' && first != 'უ') {
                    System.out.println(name);
                }
            }
        }}


        // mexute davaleba
        static void removeDigits(String input) {
            String name= "";
            for (int i = 0; i < input.length(); i++) {

                char x = input.charAt(i);
                if (x >= '0' && x <= '9') continue;


                name = name + x;
            }
            System.out.println(name);
        }



        //meshvide davaleba
    public static class Product {

            String title;
            int price;

            Product(String title, int price) {
                this.price = price;
                this.title = title;

            }

        }
        static class ProductSorter {
        List<Product> products;
           public ProductSorter(List<Product> products){
            this.products=products;
        }









        }
    }

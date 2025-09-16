import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Menu {
    public void menu(){
        ArrayList<String> productsName = new ArrayList<>();
        double[] prices = new double[80];
        HashMap<String, Integer> stock = new HashMap<>();

        addProduct(productsName, prices, stock, "Milk", 1200.0, 40);
        addProduct(productsName, prices, stock, "Bread", 500.0, 30);
        addProduct(productsName, prices, stock, "Cheese", 1500.0, 20);
        addProduct(productsName, prices, stock, "Butter", 800.0, 15);

        Shop s = new Shop();
        String[] options = {"1","2","3","4","5","6"};
        boolean flag = true;
        JOptionPane.showMessageDialog(null, "Welcome to the inventory system!", "Welcome", JOptionPane.INFORMATION_MESSAGE, null);
        while (flag){

            String option = JOptionPane.showInputDialog(null, """
                Choose an option
                1. Add products
                2. Show Products
                3. Buy Product
                4. Statistics
                5. Search product by name
                6. Exit""",  "Options", JOptionPane.QUESTION_MESSAGE, null, options, options[0]).toString();


            switch (option){
                case "1":
                    s.addProducts(productsName, prices, stock);
                    break;
                case "2":
                    if (productsName.isEmpty()){
                        JOptionPane.showMessageDialog(null, "There are no products", "No products", JOptionPane.WARNING_MESSAGE, null);
                    }else{
                        s.showProducts(productsName, prices, stock);
                    }

                    break;
                case "3":
                    if (productsName.isEmpty()){
                        JOptionPane.showMessageDialog(null, "There are no products", "No products", JOptionPane.WARNING_MESSAGE, null);
                    }else{
                        s.buyProduct(productsName, prices, stock);
                    }
                    break;
                case "4":
                    if (productsName.isEmpty()){
                        JOptionPane.showMessageDialog(null, "There are no products", "No products", JOptionPane.WARNING_MESSAGE, null);
                    }else{
                        s.statistics(productsName, prices);
                    }
                    break;
                case "5":
                    if (productsName.isEmpty()){
                        JOptionPane.showMessageDialog(null, "There are no products", "No products", JOptionPane.WARNING_MESSAGE, null);
                    }else{
                        s.searchProductByName(productsName, prices, stock);
                    }
                    break;
                case "6":
                    flag = false;
                    break;
                default:
                    System.out.println("a");
            }
        }
    }

    public void addProduct(ArrayList<String> productsName, double[] prices, HashMap<String, Integer> stock, String name, double price, int quantity) {
        productsName.add(name);

        for (int i = 0; i < productsName.size(); i++) {
            if (productsName.get(i).equals(name)) {
                prices[i] = price;
                break;
            }
        }

        stock.put(name, quantity);
    }
}
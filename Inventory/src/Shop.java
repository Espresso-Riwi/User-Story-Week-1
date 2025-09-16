import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

public class Shop {

    public boolean validatePositive(double number){
        return number > 0;
    }

    public boolean validateNumber(String number){
        String regex = "^[+-]?([0-9]*[.])?[0-9]+([eE][+-]?[0-9]+)?$";
        return Pattern.matches(regex, number);
    }

    public boolean searchProduct(String name, ArrayList<String> productsNameList){
        for (String product : productsNameList){
            if (product.equalsIgnoreCase(name)){
                return true;
            }
        }
        return false;
    }

    public int searchIdProduct(String name, ArrayList<String> productsNameList){
        int i = 0;
        for (String product : productsNameList){
            if (product.equalsIgnoreCase(name)){
                return i;
            }
        }
        i = -1;
        return i;
    }

    public void addProducts(ArrayList<String> productsNameList, double[] productsPriceList, HashMap<String, Integer> productsStockList){

        String name = JOptionPane.showInputDialog(null, "Product name: ");

        while (name.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "The product needs to have a name.", "Needs a name", JOptionPane.WARNING_MESSAGE, null);
            name = JOptionPane.showInputDialog(null, "Product name: ");
        }

        //////////////////////////////////////////////////////////////////////////////////////

        String price = JOptionPane.showInputDialog(null, "Product price: ");
        double parsedPrice;

        while (price.trim().isEmpty() || !validateNumber(price) || !validatePositive(Double.parseDouble(price))){
            JOptionPane.showMessageDialog(null, "The product needs to have a price and be a number", "Product warning", JOptionPane.WARNING_MESSAGE, null);
            price = JOptionPane.showInputDialog(null, "Product name: ");
        }

        parsedPrice = Double.parseDouble(price);

        /////////////////////////////////////////////////////////////////////////////////////////

        String stock = JOptionPane.showInputDialog(null, "Product stock: ");
        int parsedStock;

        while (stock.trim().isEmpty() || !validateNumber(stock) || !validatePositive(Double.parseDouble(stock))){
            JOptionPane.showMessageDialog(null, "The product needs to have a stock and be a number.", "Product warning", JOptionPane.WARNING_MESSAGE, null);
            stock = JOptionPane.showInputDialog(null, "Product name: ");
        }

        parsedStock = Integer.parseInt(stock);

        ///////////////////////////////////////////////////////////////////////////////////////////

        productsNameList.add(name);

        productsPriceList[productsNameList.size()-1] = parsedPrice;

        productsStockList.put(name, parsedStock);
    }


    public void showProducts(ArrayList<String> productsNameList, double[] productsPriceList, HashMap<String, Integer> productsStockList){
        int i = 0;
        String products = "";
        for (String product : productsNameList){
            products += "Product name: "+product+"\nProduct price: "+productsPriceList[i]+"\nProduct stock: "+productsStockList.get(product)+"\n\n";
            i+=1;

        }
        JOptionPane.showMessageDialog(null, products, "Products", JOptionPane.INFORMATION_MESSAGE, null);

    }

    public void buyProduct(ArrayList<String> productsNameList, double[] productsPriceList, HashMap<String, Integer> productsStockList){
        String name = JOptionPane.showInputDialog(null, "Product name: ");
        if (searchProduct(name, productsNameList)){
            int id = searchIdProduct(name, productsNameList);
            String stock = JOptionPane.showInputDialog(null, "Product name: "+name+"\nPrice: "+productsPriceList[id]+"\nHow many do you want to buy?");

            while (stock.trim().isEmpty() || !validateNumber(stock) || !validatePositive(Integer.parseInt(stock))){
                JOptionPane.showMessageDialog(null, "The quantity needs to be a number", "Product warning", JOptionPane.WARNING_MESSAGE, null);
                stock = JOptionPane.showInputDialog(null, "Product name: "+name+"\nPrice: "+productsPriceList[id]+"\nHow many do you want to buy?");
            }

            int parsedStock = Integer.parseInt(stock);

            name = name.substring(0,1).toUpperCase() + name.substring(1).toLowerCase();

            if (productsStockList.get(name) - parsedStock < 0){
                JOptionPane.showMessageDialog(null, "If you sell, sales will exceed stock", "Product warning", JOptionPane.WARNING_MESSAGE, null);
            }else{
                productsStockList.compute(name, (k, quantity) -> (quantity - parsedStock));
            }

        }else{
            JOptionPane.showMessageDialog(null, "That product doesn't exist", "Product warning", JOptionPane.WARNING_MESSAGE, null);
        }
    }

    public void statistics(ArrayList<String> productsNameList, double[] productsPriceList){

        double greaterNumber = 0;
        String greaterName = "";
        int i = 0;

        for (String product : productsNameList){
            if (productsPriceList[i] > greaterNumber){
                greaterNumber = productsPriceList[i];
                greaterName = product;
            }
            i+=1;
        }

        double minusNumber = productsPriceList[0];
        String minusName = "";
        i = 0;
        for (String product : productsNameList){
            if (productsPriceList[i] < minusNumber){
                minusNumber = productsPriceList[i];
                minusName = product;
            }
            i+=1;
        }

        JOptionPane.showMessageDialog(null, "Greater product: "+greaterName+"\nPrice: "+greaterNumber+
                "\n\n\nMinus product: "+minusName+"\nPrice: "+minusNumber, "Product statistics", JOptionPane.INFORMATION_MESSAGE, null);
    }

    public void searchProductByName(ArrayList<String> productsNameList, double[] productsPriceList, HashMap<String, Integer> productsStockList){
        int i = 0;
        String name = JOptionPane.showInputDialog(null, "Product name to search: ");
        for (String product : productsNameList){
            if (product.equalsIgnoreCase(name)){
                JOptionPane.showMessageDialog(null, "Product name: "+product+"\nProduct price: "+productsPriceList[i]+"\nProduct stock: "+productsStockList.get(product)+"\n\n", "Product info",JOptionPane.INFORMATION_MESSAGE);
                break;
            }
            i+=1;
        }
    }
}
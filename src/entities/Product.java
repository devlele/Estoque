package entities;

public class Product {
    //Atributos
    private String name;
    private double price;
    private int quant;

    //Construtores
    public Product(){ //construtor padrão
    }
    public Product(String name, double price, int quant){
        this.name = name;
        this. price = price;
        this.quant = quant;
    }
    public Product(String name, double price){
        this.name = name;
        this. price = price;
    }

    //Getters e Setters
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public int getQuant(){
        return quant;
    }

    //Métodos
    public double totalValueStock(){
        return price * quant;
    }
    public void addProducts(int quant){
        this.quant += quant;
    }
    public void removeProduct(int quant){
        this.quant -= quant;
    }

    public String toString(){
        return name
                + ", $"
                + String.format("%.2f", price)
                + ", "
                + quant
                + " units, Total: $"
                + String.format("%.2f", totalValueStock());
    }
}
 public class Invoice implements Payable{
        private int id;
        private String description;
        private int quantity;
        private double priceperitem;


        public Invoice (int i, String d, int q, double price){
            this.id = i;
            this.description = d;
            this.quantity = q;
            this.priceperitem = price;
        }
    }
    
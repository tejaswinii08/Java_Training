public class exceptionhandling{
    public static void main(String[] args){
        int totalAmount=10000;
        int quantity=0;
        try {
            System.out.println("Order process started.");
            try{
                int PricePerItem=totalAmount/quantity;
                System.out.println("Price for Item: "+PricePerItem);
            }
            catch(ArithmeticException e){
                System.out.println("Error : Quality cannot be zero.");
            }
            System.out.println("Order details checked.");
            int[] orderIds={101,102,103};
            System.out.println("Order ID: "+orderIds[5]);
        } catch (Exception e) {
            System.out.println("Error : Unable to process the order.");
        }
        System.out.println("Application completed");
    }
}
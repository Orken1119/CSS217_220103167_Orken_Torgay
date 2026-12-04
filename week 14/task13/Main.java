package week14.task13;

public class Main {
    public static void main(String[] args) {
        TwoWayInventoryAdapter bridge = new TwoWayInventoryAdapter();
        System.out.println("Update from CRM:");
        bridge.updateSku("SKU101", 45);

        System.out.println("\nUpdate from ERP:");
        bridge.writeRecord("SKU202  0018");
        System.out.println("CRM sees SKU202=" + bridge.getSkuQty("SKU202"));
    }
}


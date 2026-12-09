package study.aop;

public class InventoryServiceImpl implements InventoryService {

    @Override
    public int checkStock(String sku) {
        System.out.println("check stock");
        return Integer.valueOf(sku.substring(4));
    }

    @Override
    public void reserveStock(String sku, int qty) {
        if(qty > 100) throw new IllegalStateException("IllegalStateException");
        System.out.println("reserve stock");
    }
}

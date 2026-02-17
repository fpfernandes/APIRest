package petstore;

import java.time.OffsetDateTime;

public class Order {
    public int id;
    public int petId;
    public int quantity;
    public OffsetDateTime shipDate;
    public String status;
    public Boolean complete;
}


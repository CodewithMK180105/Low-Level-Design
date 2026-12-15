package domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Floor {
    private UUID id;
    private int floorNumber;
    private List<ParkingSlot> slots;

    public Floor(int floorNumber) {
        this.id=UUID.randomUUID();
        this.floorNumber=floorNumber;
        this.slots=new ArrayList<>();
    }
}
package kr.ac.kopo.janrendel11.Web_Project.dto;

import kr.ac.kopo.janrendel11.Web_Project.entity.Item;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Item item;
    private String size;

    public int getTotalPrice() {
        return item.getPrice();
    }
}

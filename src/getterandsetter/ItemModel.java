package getterandsetter;

import java.io.File;
import java.io.FileInputStream;

public class ItemModel {
        private String itemId;
        private String itemName;
        private String itemPrice;
        private String itemCategory;
        private String itemDescription;
        private FileInputStream itemImage=null;
    
        // Getters
        public String getItemId() {
            return itemId;
        }
    
        public String getItemName() {
            return itemName;
        }
    
        public String getItemPrice() {
            return itemPrice;
        }
    
        public String getItemCategory() {
            return itemCategory;
        }
    
        public String getItemDescription() {
            return itemDescription;
        }
    
        public FileInputStream getItemImage() {
            return itemImage;
        }
    
        // Setters
        public void setItemId(String itemId) {
            this.itemId = itemId;
        }
    
        public void setItemName(String itemName) {
            this.itemName = itemName;
        }
    
        public void setItemPrice(String itemPrice) {
            this.itemPrice = itemPrice;
        }
    
        public void setItemCategory(String itemCategory) {
            this.itemCategory = itemCategory;
        }
    
        public void setItemDescription(String itemDescription) {
            this.itemDescription = itemDescription;
        }
    
        public void setItemImage(FileInputStream itemImage) {
            this.itemImage = itemImage;
        }
}

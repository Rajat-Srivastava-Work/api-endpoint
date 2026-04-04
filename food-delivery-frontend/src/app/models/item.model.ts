export interface Item {
  itemId: number;
  itemName: string;
  category: string;
  quantity: number;
  cost: number;
  restaurant?: any; // Restaurants
}
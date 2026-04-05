export interface Item {
  itemId: number;
  itemName: string;
  category: string;
  quantity: number;
  cost: number;
  restaurant?: any; // Restaurants
}

export interface AddItemRequest{
  itemName: string;
  category: string;
  quantity: number;
  cost: number;
  restaurant?: any;
}

export interface AddCartItemRequest{
   itemName: string;
  category: string;
  quantity: number;
  cost: number;
  restaurant?: any;
}
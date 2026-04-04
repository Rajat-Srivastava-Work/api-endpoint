import { Customer } from './customer.model';
import { Item } from './item.model';

export interface FoodCart {
  cartId: number;
  customer: Customer;
  itemList: Item[];
}
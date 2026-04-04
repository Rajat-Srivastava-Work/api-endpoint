import { Address } from './address.model';
import { Item } from './item.model';

export interface Restaurant {
  restaurantId: number;
  restaurantName: string;
  managerName: string;
  contactNumber: string;
  restaurantEmail: string;
  password?: string;
  authorizationStatus: string;
  address: Address;
  itemList?: Item[];
}

export interface RestaurantViewDto {
  restaurantId: number;
  restaurantName: string;
  managerName: string;
  contactNumber: string;
  authorizationStatus: string;
  address: Address;
}
import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantManageItemsComponent } from './restaurant-manage-items.component';

describe('RestaurantManageItemsComponent', () => {
  let component: RestaurantManageItemsComponent;
  let fixture: ComponentFixture<RestaurantManageItemsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantManageItemsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantManageItemsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

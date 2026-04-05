import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantViewItemsComponent } from './restaurant-view-items.component';

describe('RestaurantViewItemsComponent', () => {
  let component: RestaurantViewItemsComponent;
  let fixture: ComponentFixture<RestaurantViewItemsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantViewItemsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantViewItemsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

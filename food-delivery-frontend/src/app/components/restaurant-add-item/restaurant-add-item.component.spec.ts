import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantAddItemComponent } from './restaurant-add-item.component';

describe('RestaurantAddItemComponent', () => {
  let component: RestaurantAddItemComponent;
  let fixture: ComponentFixture<RestaurantAddItemComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantAddItemComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantAddItemComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

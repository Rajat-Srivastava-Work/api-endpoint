import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantEditItemComponent } from './restaurant-edit-item.component';

describe('RestaurantEditItemComponent', () => {
  let component: RestaurantEditItemComponent;
  let fixture: ComponentFixture<RestaurantEditItemComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantEditItemComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantEditItemComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

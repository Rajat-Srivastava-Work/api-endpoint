import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantAnalyticsComponent } from './restaurant-analytics.component';

describe('RestaurantAnalyticsComponent', () => {
  let component: RestaurantAnalyticsComponent;
  let fixture: ComponentFixture<RestaurantAnalyticsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantAnalyticsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantAnalyticsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

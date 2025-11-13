import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UpdateCinemaPlace } from './update-cinema-place';

describe('UpdateCinemaPlace', () => {
  let component: UpdateCinemaPlace;
  let fixture: ComponentFixture<UpdateCinemaPlace>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UpdateCinemaPlace]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UpdateCinemaPlace);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

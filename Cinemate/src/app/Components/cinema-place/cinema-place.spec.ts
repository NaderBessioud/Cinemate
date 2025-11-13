import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CinemaPlace } from './cinema-place';

describe('CinemaPlace', () => {
  let component: CinemaPlace;
  let fixture: ComponentFixture<CinemaPlace>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CinemaPlace]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CinemaPlace);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

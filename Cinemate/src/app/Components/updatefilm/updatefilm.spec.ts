import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Updatefilm } from './updatefilm';

describe('Updatefilm', () => {
  let component: Updatefilm;
  let fixture: ComponentFixture<Updatefilm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Updatefilm]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Updatefilm);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

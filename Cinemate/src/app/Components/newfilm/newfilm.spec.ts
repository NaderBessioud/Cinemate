import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Newfilm } from './newfilm';

describe('Newfilm', () => {
  let component: Newfilm;
  let fixture: ComponentFixture<Newfilm>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Newfilm]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Newfilm);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

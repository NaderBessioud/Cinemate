import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TicketsGenerator } from './tickets-generator';

describe('TicketsGenerator', () => {
  let component: TicketsGenerator;
  let fixture: ComponentFixture<TicketsGenerator>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TicketsGenerator]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TicketsGenerator);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

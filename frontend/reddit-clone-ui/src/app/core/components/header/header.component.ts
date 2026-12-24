import { Component, Input } from '@angular/core';
import { MatSidenav } from '@angular/material/sidenav';
import { NavigationService } from 'app/core/services/navigation/navigation.service';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css'],
})
export class HeaderComponent {

  @Input() snav!: MatSidenav;

  constructor(private navigationService: NavigationService) {}

  public navigate(url: string) {
    this.navigationService.navigate(url);
  }
}

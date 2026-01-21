import {Component, OnInit} from '@angular/core';
import {MenuItem} from 'primeng/api';
import {AppSearchMenu, AppSearchMenuItem} from './app.tobar-search.model';
import {InputGroup} from 'primeng/inputgroup';
import {Button} from 'primeng/button';
import {FormsModule} from '@angular/forms';
import {SplitButton} from 'primeng/splitbutton';
import {of} from 'rxjs';
import {Router} from '@angular/router';
import {InputText} from 'primeng/inputtext';
import {TopbarSearchService} from '../../../services/topbar-search.service';


@Component({
  selector: '[app-topbar-search]',
  imports: [
    InputGroup,
    Button,
    FormsModule,
    SplitButton,
    InputText
  ],
  templateUrl: './app.topbar-search.html',
  standalone: true,
  styleUrl: './app.topbar-search.scss'
})
export class AppTopbarSearch implements OnInit {

  searchOptions: MenuItem[] = [];
  selectedSearchItem!: AppSearchMenuItem;
  searchTerm: string = '';

  constructor(
    private router: Router,
    private topbarSearchService: TopbarSearchService
  ) {

  }

  ngOnInit(): void {
        this.searchOptions = this.topbarSearchService.getSearchMenu().menuItems.map((item: AppSearchMenuItem) => {
          return {
            id: item.id,
            label: item.label,
            icon: item.icon,
            command: () => this.selectedSearchItem = item
          }
        })

        this.selectedSearchItem = this.topbarSearchService.getSearchMenu().menuItems[0];
    }


  onSearch() {
    this.onSearchSelected(this.selectedSearchItem, this.searchTerm);
    console.log('onSearchSelected', this.selectedSearchItem);
  }

  /**
   * Executed when the search is executed, if match is found, will route to the gene card, if not... tbd
   * @param menuItem
   * @param searchTerm
   */
  onSearchSelected(menuItem: AppSearchMenuItem, searchTerm?: string) {
    const searchType = (menuItem as any)['searchType'];
    console.log(searchType);
    console.log('hahaha:' + searchTerm);
    this.router.navigate(
      ['/forms/topbar-search'],
      // {
      //   queryParams: {
      //     ["query"]: CommonUtils.serializeObject({
      //       [menuItem.searchParam]: [{
      //         value: this.getSearchTermByFilterType(searchTerm?.trim(), searchType),
      //         matchMode: menuItem.searchMatchMode
      //       }]
      //     })
      //   }
      // }
    );
  }


}

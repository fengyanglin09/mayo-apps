import {Component, OnDestroy, OnInit} from '@angular/core';
import {DialogService, DynamicDialogRef} from 'primeng/dynamicdialog';
import {ActivatedRoute, Router} from '@angular/router';
import {DialogRouteRefreshService} from '../../services/dialog-route-refresh-service';


@Component({
  selector: 'app-dialog-route',
  imports: [],
  templateUrl: './dialog-route.html',
  styleUrl: './dialog-route.css',
  standalone: true
})
export class DialogRoute implements OnInit, OnDestroy {

    private ref: DynamicDialogRef | null = null;

    constructor(
      private dialogService: DialogService,
      private route: ActivatedRoute,
      private router: Router,
      private dialogRouteRefreshService: DialogRouteRefreshService
    ) {}

    ngOnInit(): void {
        const dialog = this.route.snapshot.data['dialog'];
        const refreshKey =  this.route.snapshot.data['refreshKey'];//this is used to trigger refresh of the parent page when the dialog is closed. The parent page should listen to router events and check for this key in the state to know when to refresh.

        if (!dialog) {
            throw new Error('DialogRoute: dialog not configured');
        }

        const returnUrl = this.route.snapshot.queryParams['returnUrl'] ?? dialog.closeTo ?? '/';

        this.ref = this.dialogService.open(dialog.component, {
            header: dialog.header,
            width: dialog.width ?? '500px',
            height: dialog.height ?? '600px',
            data: {
                ...this.route.snapshot.params,
                ...this.route.snapshot.queryParams
            }
        });

        this.ref?.onClose.subscribe((status) => {

            if(status && refreshKey){
                // console.log("closed success");
              this.dialogRouteRefreshService.trigger(refreshKey);
            }

            this.router.navigate([returnUrl]);
        });
    }

    ngOnDestroy(): void {
      this.ref?.close();
    }

}

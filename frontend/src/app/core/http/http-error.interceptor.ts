import { HttpInterceptorFn } from '@angular/common/http';
import {inject} from "@angular/core";
import {HttpErrorHandlerService} from "./http-error-handler.service";
import {catchError} from "rxjs";

export const httpErrorInterceptor: HttpInterceptorFn = (req, next) => {
    const errorHandler = inject(HttpErrorHandlerService);

    //next(req) returns an Observable of the HTTP response stream
    return next(req).pipe(
        catchError(err => errorHandler.handle(err))
    );
};

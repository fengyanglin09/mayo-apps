import { Injectable } from '@angular/core';
import {HttpErrorResponse} from "@angular/common/http";
import {throwError} from "rxjs";


export interface ApiError {
    status: number;
    message: string;
    details?: unknown;
}

@Injectable({
  providedIn: 'root'
})
export class HttpErrorHandlerService {

    handle(error: unknown) {
        if (error instanceof HttpErrorResponse) {
            return throwError(() => this.mapHttpError(error));
        }

        return throwError(() => ({
            status: 0,
            message: 'Unexpected error occurred'
        } as ApiError));
    }

    private mapHttpError(error: HttpErrorResponse): ApiError {
        switch (error.status) {
            case 0:
                return {
                    status: 0,
                    message: 'Network error. Please check your connection.'
                };

            case 401:
                return {
                    status: 401,
                    message: 'Unauthorized. Please sign in again.'
                };

            case 403:
                return {
                    status: 403,
                    message: 'You do not have permission to perform this action.'
                };

            case 404:
                return {
                    status: 404,
                    message: 'Requested resource was not found.'
                };

            case 500:
                return {
                    status: 500,
                    message: 'Server error. Please try again later.'
                };

            default:
                return {
                    status: error.status,
                    message: error.error?.message || 'Unexpected server error',
                    details: error.error
                };
        }
    }
}

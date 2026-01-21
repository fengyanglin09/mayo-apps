import {inject, Injectable} from '@angular/core';
import {HttpClient, HttpHeaders, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {ENVIRONMENT} from "../config/environment.token";


export interface ApiOptions {
    headers?: HttpHeaders;
    params?: HttpParams | Record<string, string | number | boolean>;
    withCredentials?: boolean;
}

@Injectable({
  providedIn: 'root'
})
export class ApiClientService {

    private readonly http = inject(HttpClient);
    private readonly env = inject(ENVIRONMENT);

    private get baseUrl(): string {
        return this.env.apiBaseUrl;
    }

    get<T>(url: string, options?: ApiOptions): Observable<T> {
        return this.http.get<T>(
            this.buildUrl(url),
            this.normalizeOptions(options)
        );
    }

    post<T>(url: string, body: unknown, options?: ApiOptions): Observable<T> {
        return this.http.post<T>(
            this.buildUrl(url),
            body,
            this.normalizeOptions(options)
        );
    }

    put<T>(url: string, body: unknown, options?: ApiOptions): Observable<T> {
        return this.http.put<T>(
            this.buildUrl(url),
            body,
            this.normalizeOptions(options)
        );
    }

    delete<T>(url: string, options?: ApiOptions): Observable<T> {
        return this.http.delete<T>(
            this.buildUrl(url),
            this.normalizeOptions(options)
        );
    }

    private buildUrl(url: string): string {
        // console.log('baseUrl:', this.baseUrl);
        // console.log('finalUrl:', `${this.baseUrl}/${url}`);
        return url.startsWith('http')
            ? url
            : `${this.baseUrl}/${url}`;
    }

    private normalizeOptions(options?: ApiOptions) {
        if (!options) return {};

        return {
            ...options,
            params:
                options.params instanceof HttpParams
                    ? options.params
                    : new HttpParams({ fromObject: options.params as any })
        };
    }
}

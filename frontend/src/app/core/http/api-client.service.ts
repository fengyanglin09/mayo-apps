import {inject, Injectable} from '@angular/core';
import {HttpClient, HttpContext, HttpEvent, HttpHeaders, HttpParams} from "@angular/common/http";
import {Observable} from "rxjs";
import {ENVIRONMENT} from "../config/environment.token";


export interface ApiOptions {
    headers?: HttpHeaders;
    params?: HttpParams | Record<string, string | number | boolean>;
    withCredentials?: boolean;
    observe?: 'body' | 'events' | 'response';
    reportProgress?: boolean;

    // optional, but useful
    responseType?: 'json' | 'text' | 'blob' | 'arraybuffer';
    context?: HttpContext;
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

    // -------- GET ----------
    get<T>(url: string, options?: ApiOptions): Observable<T> {
      return this.http.get<T>(this.buildUrl(url), this.normalizeOptions(options));
    }

    // -------- POST overloads ----------
    post<T>(url: string, body: unknown, options?: ApiOptions & { observe?: 'body' }): Observable<T>;
    post<T>(url: string, body: unknown, options: ApiOptions & { observe: 'events' }): Observable<HttpEvent<T>>;
    post<T>(url: string, body: unknown, options: ApiOptions & { observe: 'response' }): Observable<any>;

    post<T>(url: string, body: unknown, options?: ApiOptions): Observable<any> {
      return this.http.post<T>(this.buildUrl(url), body, this.normalizeOptions(options));
    }

    // (Optional) add PUT overloads similarly if you need progress there too
    put<T>(url: string, body: unknown, options?: ApiOptions): Observable<T> {
      return this.http.put<T>(this.buildUrl(url), body, this.normalizeOptions(options));
    }

    delete<T>(url: string, options?: ApiOptions): Observable<T> {
      return this.http.delete<T>(this.buildUrl(url), this.normalizeOptions(options));
    }

    private buildUrl(url: string): string {
      return url.startsWith('http') ? url : `${this.baseUrl}/${url}`;
    }

    private normalizeOptions(options?: ApiOptions) {
      if (!options) return {};

      return {
        ...options,
        params:
          options.params instanceof HttpParams
            ? options.params
            : options.params
              ? new HttpParams({ fromObject: options.params as any })
              : undefined
      };
    }
}

import {
  ApplicationConfig, inject,
  provideAppInitializer,
  provideBrowserGlobalErrorListeners,
  provideZonelessChangeDetection
} from '@angular/core';
import {provideRouter, withEnabledBlockingInitialNavigation, withInMemoryScrolling} from '@angular/router';

import { routes } from './app.routes';
import {provideHttpClient, withFetch, withInterceptors} from '@angular/common/http';
import {provideAnimationsAsync} from '@angular/platform-browser/animations/async';
import {providePrimeNG} from 'primeng/config';
import {AppAuthenticationService} from './core/services/app-authentication';
import Aura from '@primeuix/themes/aura';
import {CORE_PROVIDERS} from './core/config/core.providers';
import {httpErrorInterceptor} from './core/http/http-error.interceptor';
import {MessageService} from 'primeng/api';
import {provideQuillConfig} from 'ngx-quill';

export const appConfig: ApplicationConfig = {
  providers: [
    ... CORE_PROVIDERS,
    provideRouter(routes, withInMemoryScrolling({
      anchorScrolling: 'enabled',
      scrollPositionRestoration: 'enabled'
    }), withEnabledBlockingInitialNavigation()),
    provideHttpClient(withFetch()
      ,withInterceptors([httpErrorInterceptor])),
    provideAnimationsAsync(),
    providePrimeNG({
      ripple: false,
      inputStyle: 'filled',
      theme: {
        preset: Aura,
        options: {
          darkModeSelector: 'none', // or '.dark-mode' if you want manual control
          cssLayer: {
            name: 'primeng',
            order: 'theme, base, primeng'
          }
        }
      }
    }),
    provideBrowserGlobalErrorListeners(),
    provideZonelessChangeDetection(),
    provideAppInitializer(() => {
      const auth = inject(AppAuthenticationService);
      return auth.loadAuthenticationState(); // returns void or Promise
    }),
    provideAppInitializer(() => {
      const auth = inject(AppAuthenticationService);
      return auth.loadAuthenticatedUser(); // returns void or Promise
    }),
    provideQuillConfig({})

  ]
};

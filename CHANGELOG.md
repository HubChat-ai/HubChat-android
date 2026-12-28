# Changelog

## Unreleased
- The license is now Apache License 2.0. Versions up to 1.1.0 stay under the MIT License.

## 1.1.0
- `identify()`, `logout()` and `setScreen()` called while the page is still loading are no longer lost.
- A page that failed to load (for example offline) is loaded again on the next `open()`.
- The app no longer closes when the system ends the chat page's process.
- Links to other sites and apps open outside the panel, also after the first activity is gone.
- Opening the panel twice no longer stacks two screens.
- Listeners may add or remove listeners while they are being called.
- Includes everything listed under 1.0.3 and 1.0.4, which were not published.

## 1.0.4
- `identify()` and `logout()` for logged-in users (name, mobile, email, national code, custom data, signed with HMAC).

## 1.0.3
- `setScreen()` shows operators which app screen the user is on.

## 1.0.2
- Documentation for users.

## 1.0.0
- First release.

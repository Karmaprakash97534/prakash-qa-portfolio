# OrangeHRM Build 1 — Locator Discovery Guide

> Purpose: verify selectors against the actual QEdge Build 1 page before trusting automation. This guide does not claim that any selector below has been confirmed in the live DOM.

## 1. Safety and setup

- Use only the authorized training environment and account.
- Do not paste passwords, cookies, tokens or employee data into DevTools snippets, screenshots, reports or GitHub.
- Start with the public login page. Do not attempt to bypass authentication.
- Prefer read-only inspection. Do not submit forms or change application data during locator discovery.

## 2. Browser DevTools workflow

1. Open the configured Build 1 URL in Chrome.
2. Press F12 and select **Elements**.
3. Use the element picker (Ctrl+Shift+C) and select the visible Username field.
4. Inspect its tag, `id`, `name`, accessible label and stable attributes.
5. Repeat for Password and LOGIN.
6. Check whether the field is inside an iframe. If so, record the frame name or URL.
7. Verify each candidate locator in the Console or Playwright Inspector.
8. Record the observation date, browser version and page URL (never include credentials).
9. Re-check selectors after any application update.

## 3. Candidate selector worksheet

| Control | Previously used candidate | Verified against Build 1? | Actual stable locator | Notes |
|---|---|---|---|---|
| Username | `#txtUsername` | No | [fill after inspection] | Confirm id/name/label |
| Password | `#txtPassword` | No | [fill after inspection] | Never capture its value |
| Login button | `#btnLogin` | No | [fill after inspection] | Confirm accessible name |
| Forgot password | Text: `Forgot your password?` | No | [fill after inspection] | Confirm link target |

Do not change the verification column to Yes until the selector has been checked in the live DOM.

## 4. Playwright locator verification examples

Run these only after opening the page in an authorized local browser session. They inspect candidate counts and do not submit the form.

```javascript
const candidates = {
  usernameId: page.locator('#txtUsername'),
  usernameName: page.locator('input[name="txtUsername"]'),
  passwordId: page.locator('#txtPassword'),
  loginId: page.locator('#btnLogin'),
  loginByRole: page.getByRole('button', { name: /^login$/i })
};

for (const [name, locator] of Object.entries(candidates)) {
  console.log(name, await locator.count());
}
```

A count of one is a useful signal, not complete proof. Also verify visibility, enabled state, uniqueness and that the locator points to the intended control.

## 5. Locator quality rules

Preferred order:
1. Accessible role and name (for example, `getByRole`).
2. Associated label (`getByLabel`).
3. Stable, application-owned test ID (`getByTestId`).
4. Stable id/name attributes confirmed in the DOM.
5. CSS/XPath only when better options are unavailable.

Avoid:
- Absolute XPath and long ancestor chains.
- Generated CSS classes or positional selectors such as `:nth-child()` unless unavoidable.
- Selecting a password field by its value.
- Assuming selectors from a different OrangeHRM version match Build 1.

## 6. Evidence record

| Field | Observation |
|---|---|
| Build URL | [URL] |
| Version shown on page | [observed value] |
| Date and timezone | [date/time] |
| Browser/version | [actual value] |
| Control | [Username / Password / Login] |
| Candidate locator | [selector] |
| Match count | [number] |
| Visible and enabled | [yes/no] |
| Verified by | [name/role] |
| Evidence | [redacted screenshot or notes] |

## 7. Automation readiness gate

- [ ] Login page loads in the target environment.
- [ ] Username locator is unique and points to the correct field.
- [ ] Password locator is unique and points to the correct field.
- [ ] Login control locator is unique and points to the correct control.
- [ ] Error message locator is identified from an observed invalid-login response.
- [ ] Tests use dummy credentials for negative cases.
- [ ] Positive login test uses a dedicated authorized test account from a secure local environment variable or secret store.
- [ ] No credentials or session data are committed.

Until these checks are complete, keep live-site automation status **NOT RUN**. CI compile and test-discovery checks are not live application execution.

# RSA key handling

Private RSA keys are local secrets and must never be committed.

Generate a fresh pair from the repository root by running the `GenerateKayPair` class. It writes:
- `secrets/private.pem` — private signing key (ignored by Git)
- `secrets/public.pem` — corresponding public verification key (ignored by Git)

The main authentication service reads these through `RSA_PRIVATE_KEY_PATH` and `RSA_PUBLIC_KEY_PATH`. Defaults are `file:./secrets/private.pem` and `file:./secrets/public.pem`.

The product service must use the matching public key. Set `RSA_PUBLIC_KEY_PATH` to the generated public key's file URI in that service's runtime environment, or install the public key as its local classpath resource. Do not copy the private key into either service's source tree.

The private keys previously tracked in this repository should be treated as compromised. Any deployment that used them must rotate to a newly generated pair and invalidate tokens signed with the old key.

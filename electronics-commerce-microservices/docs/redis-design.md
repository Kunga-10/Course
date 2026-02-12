# Redis Caching Strategy

- Keys:
  - `product::all`
  - `product::{id}`
- TTL: 10 minutes (configurable)
- Eviction:
  - On create/update/delete: evict all product cache entries.
- Recommended policy:
  - Redis `allkeys-lru` in production for catalog cache pressure.

### Object-oriented design

An `Order` composes `OrderLine` values, which contain `Product` values. Records provide value-based `equals` and `hashCode`; their components are immutable, and the order copies its input list with `List.copyOf`. The returned list is unmodifiable, so neither the original list nor a caller can change an order after construction. `BigDecimal` avoids binary floating-point rounding in prices.

`PricingStrategy` separates pricing from the order. `StandardPricing` overrides its method, while another implementation or lambda can calculate a different total without changing `Order`: this is polymorphism through an interface.

### Collections and generics

`OrderBook` uses a map for lookup by unique ID, a set to deduplicate product names, and lists to preserve order. It rejects duplicate or unknown IDs rather than silently ignoring them. `mapValues` is a generic method: `? extends T` accepts producers of `T` or its subtypes, while `? super T` allows a function that accepts a supertype of `T`. Its returned list is an immutable snapshot.
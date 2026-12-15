## Interaction Flows

1. **Entry Flow:**
   - Driver enters, gets a slot, gets a ticket.

2. **Exit Flow:**
   - Driver exits, shows the ticket, price computed (minimum of flat and hourly pricing).
   - Pays the amount (with retries if it fails).
   - Gets the receipt, slot released, ticket deactivated to avoid multiple entry.

3. **Admin Flow:**
   - Admin requests to add floor, add slots, or update pricing.

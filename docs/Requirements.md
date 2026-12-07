# System requirements (agreed project design)
- FR1: Student IDs exactly nine ASCII digits; course codes three uppercase ASCII letters and three ASCII digits. Null, empty and malformed inputs throw IllegalArgumentException.
- FR2: All prerequisites must be completed; no prerequisites means eligible. Invalid/ineligible attempts leave state unchanged.
- FR3: Positive capacity; enroll eligible students if space remains; reject duplicate enrollment or waitlist membership; never exceed capacity; redirect full-course requests to waitlist.
- FR4: Withdraw only enrolled students; return false and preserve state otherwise. Successful withdrawal releases a seat and triggers promotion.
- FR5: Waitlist is FIFO, unique, for eligible students when course is full. Promotion removes first waiting student and enrolls them when space exists.
- Scope: single-threaded Java in-memory system, consistent Student identity by ID, no database or GUI.

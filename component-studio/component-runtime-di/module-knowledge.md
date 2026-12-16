# Module knowledge — component-runtime-di

[2026-12-16 | QTDI-3817] Studio components may rename the shared DynamicMetadata (e.g. lowercase); DiRecordVisitor must index dynamic columns by their original stable name (nameToIndex), never by the live metadata name.

[2026-12-16 | QTDI-3817] DiRecordVisitor.handleDynamic must never fall back to the mutable column name when the stable key is absent from nameToIndex (a new column named like a renamed one, e.g. Foo->foo, would overwrite it); derive the appended index from getColumnCount()-1.

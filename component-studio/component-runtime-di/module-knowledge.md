# Module knowledge — component-runtime-di

[2026-12-16 | QTDI-3817] Studio components may rename the shared DynamicMetadata (e.g. lowercase); DiRecordVisitor must index dynamic columns by their original stable name (nameToIndex), never by the live metadata name.

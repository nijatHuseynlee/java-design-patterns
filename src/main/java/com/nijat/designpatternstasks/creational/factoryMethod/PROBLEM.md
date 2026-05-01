# Factory Method: Cloud Storage Export System

## Problem Statement

A data analytics platform allows users to export their reports to different cloud storage providers — AWS S3, Google Cloud Storage, and Azure Blob Storage. The core export workflow is always the same: validate the report data, serialize it, upload it, and return a download URL. However, the actual storage client used to perform the upload differs per provider.

Currently, the `ExportService` class contains a chain of `if/else` blocks at the top of the export method to instantiate the correct storage client based on the user's configured provider. This means every time a new cloud provider is added (e.g., Dropbox, MinIO), the `ExportService` must be modified — even though its core export logic does not change at all. The class has become a maintenance burden: it owns both the workflow orchestration and the responsibility of knowing how to construct every provider-specific client.

Furthermore, each cloud provider's client has its own initialization requirements — AWS S3 needs region and bucket name, GCS needs a project ID and service account key, Azure needs a connection string and container name. All of this provider-specific construction logic is currently mixed into the `ExportService`, making it impossible for provider-specific configuration to evolve independently without touching the core service.

The workflow of exporting a report should be defined once and reused across all providers. What needs to vary is only the creation of the storage client — and that decision should not live inside the class that orchestrates the export.

## Your Task

1. **Identify** why placing client instantiation inside `ExportService` violates the Single Responsibility and Open/Closed principles
2. **Design** a solution where `ExportService` defines the export workflow but delegates storage client creation to subclasses
3. **Implement** the solution in Java with at least 3 cloud providers
4. **Demonstrate** that adding a new cloud provider requires no changes to the existing export workflow

## Success Criteria

- `ExportService` contains zero `if/else` or `switch` blocks for selecting a storage client
- The export workflow is defined once and shared across all provider implementations
- Adding a new cloud provider requires only adding new classes, not modifying existing ones
- Each provider's client construction logic is fully isolated within its own class

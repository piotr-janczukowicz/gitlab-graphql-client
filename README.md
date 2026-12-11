# gitlab-graphql-client

Typed Java 21 client for the GitLab GraphQL API. A query is a lambda over generated selectors, so a field you did not
select cannot be read, and the query sent contains exactly the fields the lambda reads.

[![Maven Central](https://img.shields.io/maven-central/v/io.github.piotr-janczukowicz/gitlab-graphql-client)](https://central.sonatype.com/artifact/io.github.piotr-janczukowicz/gitlab-graphql-client)
![Java 21](https://img.shields.io/badge/Java-21-orange.svg)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![Build](https://github.com/piotr-janczukowicz/gitlab-graphql-client/actions/workflows/main.yml/badge.svg)](https://github.com/piotr-janczukowicz/gitlab-graphql-client/actions/workflows/main.yml)
[![Codacy Coverage](https://app.codacy.com/project/badge/Coverage/511352fc8f944a31bbf991777b59c43d)](https://app.codacy.com/gh/piotr-janczukowicz/gitlab-graphql-client/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_coverage)
[![Codacy Badge](https://app.codacy.com/project/badge/Grade/511352fc8f944a31bbf991777b59c43d)](https://app.codacy.com/gh/piotr-janczukowicz/gitlab-graphql-client/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)

## Why this library

- **Generated from GitLab's own schema.** The selectors, enums and input records are built from the schema gitlab.com
  serves, so every type and field of the [GraphQL API](https://docs.gitlab.com/api/graphql/) has a typed counterpart.
- **You fetch what you read.** A query is a lambda over the selectors: the query sent contains exactly the fields the
  lambda reads, and a field you did not select cannot be read.
- **Safe when GitLab adds values.** An enum value the library does not know reads as `UNRECOGNIZED` instead of throwing,
  so a new value on GitLab's side does not break your code.
- **The boring parts are handled.** Authentication, retries and rate limits come from
  [gitlab-client](https://github.com/piotr-janczukowicz/gitlab-client), pages are followed lazily as a `Stream`, file
  uploads are sent as GraphQL multipart requests, and a failed query is a typed exception that carries GitLab's errors.
- **Experiments are marked.** A field, argument or enum value that GitLab marks as an experiment carries `@Experimental`:
  it may change or disappear in any GitLab release, and an instance may have it switched off.
- **Small on purpose.** Synchronous queries and mutations; no async API and no subscriptions.

## Install

**Requirements:** Java 21. The library is a Java module, `io.github.piotr_janczukowicz.gitlabgraphqlclient`, and also
works on the class path. It is published on
[Maven Central](https://central.sonatype.com/artifact/io.github.piotr-janczukowicz/gitlab-graphql-client):

```xml
<dependency>
    <groupId>io.github.piotr-janczukowicz</groupId>
    <artifactId>gitlab-graphql-client</artifactId>
    <version>LATEST_VERSION</version>
</dependency>
```

Replace `LATEST_VERSION` with the version in the Maven Central badge at the top of this page, or with the newest entry on
the [releases page](https://github.com/piotr-janczukowicz/gitlab-graphql-client/releases). The library is new and not yet
proven in production; see the [Disclaimer](#disclaimer) before relying on it.

## Quick start

```java
record Info(String name, int stars, String owner) {}

try (GitLabClient client = GitLabClients.create(
        GitLabAuthenticationProviders.personalToken(System.getenv("GITLAB_TOKEN")), "my-app/1.0")) {
    final GitLabGraphQL graphql = GitLabGraphQL.of(client);

    final Info info = graphql.query(query -> query.project("gitlab-org/gitlab", project ->
            new Info(project.name(), project.starCount(), project.namespace(namespace -> namespace.fullPath()))));
}
```

The query sent is built from the fields the lambda reads. Requests go to `<instance>/api/graphql` of the client, so the
same code works on gitlab.com, GitLab Dedicated and a self-managed instance.

Authenticate with a personal, project or group access token or an OAuth 2.0 token. GitLab does not accept a CI/CD job
token on the GraphQL API, so `GitLabGraphQL.of` refuses a client that authenticates with one.

## Lists and pages

A connection is read as a typed `Connection`, with `items()`, `hasNext()` and `endCursor()`:

```java
final Connection<String> page = graphql.query(query -> query.project("group/project", project ->
        project.issues(Paging.first(20), issue -> issue.title())));
```

`paginate` reads every page of one connection as a lazy `Stream`. The selection gets the `Paging` to use for each page:

```java
final Stream<String> titles = graphql.paginate((query, paging) ->
        query.project("group/project", project -> project.issues(paging, issue -> issue.title())));
```

A page is fetched only when the stream needs its first item. GitLab returns at most 100 items per page. The page size is
the client's `pagination().perPage()` unless you pass a `Paging`, and reading more pages than the client's `maxPages`
fails with `PaginationLimitExceededException`.

`forEach` reads the same pages and passes each item to a consumer, so a failed request is a checked `IOException`:

```java
graphql.forEach((query, paging) ->
        query.project("group/project", project -> project.issues(paging, issue -> issue.title())),
        System.out::println);

final List<String> titles = new ArrayList<>();
graphql.forEach(Paging.first(50), (query, paging) ->
        query.project("group/project", project -> project.issues(paging, issue -> issue.title())),
        titles::add);
```

## Arguments, enums and inputs

A field's required arguments are plain parameters. Its optional ones go into a generated record, such as
`GitLabProjectIssuesFilter`, in which `null` leaves an argument out. Without any optional argument there is a short form,
such as `project.issues(paging, issue -> issue.title())`. An enum field returns a generated enum, a time an `Instant`.

A mutation takes its input as a generated record:

```java
final GitLabCreateNoteInput input = new GitLabCreateNoteInput(null, issueGid, "Thanks!", null, null, null);

final List<String> errors = graphql.mutate(mutation -> mutation.createNote(input, payload -> payload.errors()));
```

GitLab reports a mutation that did nothing in the `errors` field of its payload, with HTTP 200 and no GraphQL error.
Select `errors` and treat a non-empty list as a failure. `mutate` sends the request once; the client does not retry a
mutation after a read error or a server error, because it could have taken effect.

An `Upload` argument or input field takes an `Upload` (a file name, a media type and the content), and the request is
then sent as a GraphQL multipart request.

## Interfaces and unions

A field that returns an interface has the shared fields on its selector; a union has none. Both are narrowed with `on`,
which writes `... on Type { ... }` and returns `null` when the object is another type. A class that is not a possible type
of the selector fails with `IllegalArgumentException`.

## Failures, limits and rate limits

- **Errors.** A response with GraphQL errors fails with `GitLabGraphQLException`, even when GitLab also returned data.
  Its `errors()` are the errors of the response.
- **Limits.** GitLab refuses a query text over 10,000 characters and scores the complexity of a query; both refusals fail
  with `GitLabGraphQLException`.
- **Instances differ.** The selectors follow gitlab.com's schema. A field an instance lacks (a newer field on an older
  self-managed release, an Enterprise Edition field on Community Edition, a field behind a feature flag that is off) fails
  with a `GitLabGraphQLException` naming the field.
- **Retries.** A query is sent again after a read failure or a 502, 503 or 504, under the client's retry settings for
  `GET` requests.
- **Rate limits.** GitLab answers a rate limit with a 429, which the client waits out within its rate-limit wait limits.
  Beyond them the request fails with `GitLabRateLimitException`, and later requests fail the same way without being sent
  until the reset.

## Readable queries

The lambda runs twice: once to record the fields it reads and once to map the response. It must not have side effects.
Keep a query at two levels and give each deeper object a named method that takes its selector and returns your record:

```java
record IssueView(String iid, String title, GitLabIssueState state, String author) {}

static IssueView issueView(final GitLabIssueSelector issue) {
    return new IssueView(issue.iid(), issue.title(), issue.state(), issue.author(author -> author.username()));
}

final Stream<IssueView> issues = graphql.paginate((query, paging) ->
        query.project("group/project", project -> project.issues(paging, IssueViews::issueView)));
```

`IssueViews` stands for your own class. The same `issueView` serves every query that lists issues.

## Disclaimer

This library is generated from the GraphQL schema that gitlab.com serves. A self-managed instance can run another
release, and an instance can switch features off, so a selector may name a field your instance does not have.

**gitlab-graphql-client is tested with unit tests against mocked responses that follow the schema GitLab publishes. Verify the behavior of any query you depend on before using it in production. This library is new and not yet proven in production.**

## License

[MIT](LICENSE). The attribution of the GitLab GraphQL schema this library is generated from is in
[THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).

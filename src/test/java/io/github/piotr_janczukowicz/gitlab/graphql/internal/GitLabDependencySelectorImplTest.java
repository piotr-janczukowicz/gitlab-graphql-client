package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComponentVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyDependencyPathsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLicenseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageManager;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabDependencySelectorImplTest {

    private static final String RESPONSE = "{" + "\"componentVersion\":{\"id\": \"x\"}" + ","
            + "\"dependencyPaths\":{\"edges\": [{\"cursor\": \"x\"}]}" + "," + "\"hasDependencyPaths\":true" + ","
            + "\"id\":\"x\"" + "," + "\"licenses\":[{\"name\": \"x\"}]" + "," + "\"location\":{\"blobPath\": \"x\"}"
            + "," + "\"malware\":true" + "," + "\"name\":\"x\"" + "," + "\"packager\":\"BUNDLER\"" + ","
            + "\"reachability\":\"UNKNOWN\"" + "," + "\"trackedRefsCount\":1" + "," + "\"version\":\"x\"" + ","
            + "\"vulnerabilities\":{\"nodes\": [{\"aiExplanationAvailable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilityCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDependencySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.componentVersion(GitLabComponentVersionSelector::id));
        values.add(selector.dependencyPaths(
                GitLabDependencyDependencyPathsFilterBuilder.builder()
                        .after("x")
                        .before("x")
                        .limit(1)
                        .build(),
                child -> child.edges(GitLabDependencyPathEdgeSelector::cursor)));
        values.add(selector.hasDependencyPaths());
        values.add(selector.id());
        values.add(selector.licenses(GitLabLicenseSelector::name));
        values.add(selector.location(GitLabLocationSelector::blobPath));
        values.add(selector.malware());
        values.add(selector.name());
        values.add(selector.packager());
        values.add(selector.reachability());
        values.add(selector.trackedRefsCount());
        values.add(selector.version());
        values.add(selector.vulnerabilities(Paging.first(1), GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.vulnerabilityCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDependencySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dependencyPaths(child -> child.edges(GitLabDependencyPathEdgeSelector::cursor)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDependencySelectorImpl::new, GitLabDependencySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        true,
                        "x",
                        List.of("x"),
                        "x",
                        true,
                        "x",
                        GitLabPackageManager.BUNDLER,
                        GitLabReachabilityType.UNKNOWN,
                        1,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDependencySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDependencySelectorImpl::new, GitLabDependencySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComponentVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyAggregationDependencyPathsFilterBuilder;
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
class GitLabDependencyAggregationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"componentVersion\":{\"id\": \"x\"}" + ","
            + "\"dependencyPaths\":{\"edges\": [{\"cursor\": \"x\"}]}" + "," + "\"id\":\"x\"" + ","
            + "\"licenses\":[{\"name\": \"x\"}]" + "," + "\"location\":{\"blobPath\": \"x\"}" + "," + "\"malware\":true"
            + "," + "\"name\":\"x\"" + "," + "\"occurrenceCount\":1" + "," + "\"packager\":\"BUNDLER\"" + ","
            + "\"projectCount\":1" + "," + "\"reachability\":\"UNKNOWN\"" + "," + "\"version\":\"x\"" + ","
            + "\"vulnerabilities\":{\"nodes\": [{\"aiExplanationAvailable\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilityCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyAggregationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.componentVersion(GitLabComponentVersionSelector::id));
        values.add(selector.dependencyPaths(
                GitLabDependencyAggregationDependencyPathsFilterBuilder.builder()
                        .after("x")
                        .before("x")
                        .limit(1)
                        .build(),
                child -> child.edges(GitLabDependencyPathEdgeSelector::cursor)));
        values.add(selector.id());
        values.add(selector.licenses(GitLabLicenseSelector::name));
        values.add(selector.location(GitLabLocationSelector::blobPath));
        values.add(selector.malware());
        values.add(selector.name());
        values.add(selector.occurrenceCount());
        values.add(selector.packager());
        values.add(selector.projectCount());
        values.add(selector.reachability());
        values.add(selector.version());
        values.add(selector.vulnerabilities(Paging.first(1), GitLabVulnerabilitySelector::aiExplanationAvailable));
        values.add(selector.vulnerabilityCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDependencyAggregationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dependencyPaths(child -> child.edges(GitLabDependencyPathEdgeSelector::cursor)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyAggregationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyAggregationSelectorImpl::new,
                GitLabDependencyAggregationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        "x",
                        List.of("x"),
                        "x",
                        true,
                        "x",
                        1,
                        GitLabPackageManager.BUNDLER,
                        1,
                        GitLabReachabilityType.UNKNOWN,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDependencyAggregationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyAggregationSelectorImpl::new,
                GitLabDependencyAggregationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNugetDependencyLinkMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencyType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageDependencyLinkSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"dependency\":{\"id\": \"x\"}" + "," + "\"dependencyType\":\"DEPENDENCIES\"" + "," + "\"id\":\"x\""
                    + "," + "\"metadata\":{\"__typename\": \"NugetDependencyLinkMetadata\", \"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabPackageDependencyLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dependency(GitLabPackageDependencySelector::id));
        values.add(selector.dependencyType());
        values.add(selector.id());
        values.add(selector.metadata(child -> child.on(
                GitLabNugetDependencyLinkMetadataSelector.class, GitLabNugetDependencyLinkMetadataSelector::id)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageDependencyLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageDependencyLinkSelectorImpl::new,
                GitLabPackageDependencyLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabPackageDependencyType.DEPENDENCIES, "x", "x");
    }
}

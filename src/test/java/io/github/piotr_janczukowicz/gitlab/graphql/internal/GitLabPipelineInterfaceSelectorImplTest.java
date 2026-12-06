package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineInterfaceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commit\":{\"authorEmail\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"iid\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"project\":{\"avatarUrl\": \"x\"}" + ","
            + "\"user\":{\"active\": true}" + "," + "\"active\":true" + "," + "\"__typename\":\"Pipeline\"" + "}";

    private static List<Object> readWithArguments(final GitLabPipelineInterfaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.path());
        values.add(selector.project(GitLabProjectInterfaceSelector::avatarUrl));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.on(GitLabPipelineSelector.class, GitLabPipelineSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineInterfaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineInterfaceSelectorImpl::new,
                GitLabPipelineInterfaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", true, true);
    }
}

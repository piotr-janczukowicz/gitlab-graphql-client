package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDesignAtVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"design\":{\"description\": \"x\"}" + ","
            + "\"diffRefs\":{\"baseSha\": \"x\"}" + "," + "\"event\":\"NONE\"" + "," + "\"filename\":\"x\"" + ","
            + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"image\":\"x\"" + "," + "\"imageV432x230\":\"x\""
            + "," + "\"issue\":{\"blocked\": true}" + "," + "\"notesCount\":1" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"version\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "}";

    private static List<Object> readWithArguments(final GitLabDesignAtVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.design(GitLabDesignSelector::description));
        values.add(selector.diffRefs(GitLabDiffRefsSelector::baseSha));
        values.add(selector.event());
        values.add(selector.filename());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.image());
        values.add(selector.imageV432x230());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.notesCount());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.version(GitLabDesignVersionSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDesignAtVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDesignAtVersionSelectorImpl::new,
                GitLabDesignAtVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        GitLabDesignVersionEvent.NONE,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        1,
                        1.5,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}

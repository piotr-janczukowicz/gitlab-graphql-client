package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabImportSourceUserSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"importType\":\"NONE\"" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"placeholderUser\":{\"active\": true}" + "," + "\"reassignToUser\":{\"active\": true}" + ","
            + "\"reassignedByUser\":{\"active\": true}" + "," + "\"reassignmentError\":\"x\"" + ","
            + "\"sourceHostname\":\"x\"" + "," + "\"sourceName\":\"x\"" + "," + "\"sourceUserIdentifier\":\"x\"" + ","
            + "\"sourceUsername\":\"x\"" + "," + "\"status\":\"PENDING_REASSIGNMENT\"" + "}";

    private static List<Object> readWithArguments(final GitLabImportSourceUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.importType());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.placeholderUser(GitLabUserCoreSelector::active));
        values.add(selector.reassignToUser(GitLabUserCoreSelector::active));
        values.add(selector.reassignedByUser(GitLabUserCoreSelector::active));
        values.add(selector.reassignmentError());
        values.add(selector.sourceHostname());
        values.add(selector.sourceName());
        values.add(selector.sourceUserIdentifier());
        values.add(selector.sourceUsername());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabImportSourceUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabImportSourceUserSelectorImpl::new,
                GitLabImportSourceUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitLabImportSource.NONE,
                        "x",
                        true,
                        true,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabImportSourceUserStatus.PENDING_REASSIGNMENT);
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityTrackedRefSelectorImplTest {

    private static final String RESPONSE = "{" + "\"commit\":{\"authorEmail\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"isDefault\":true" + "," + "\"isProtected\":true" + "," + "\"name\":\"x\"" + ","
            + "\"refType\":\"BRANCH\"" + "," + "\"state\":\"TRACKED\"" + "," + "\"trackedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"vulnerabilitiesCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityTrackedRefSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commit(GitLabCommitSelector::authorEmail));
        values.add(selector.id());
        values.add(selector.isDefault());
        values.add(selector.isProtected());
        values.add(selector.name());
        values.add(selector.refType());
        values.add(selector.state());
        values.add(selector.trackedAt());
        values.add(selector.vulnerabilitiesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityTrackedRefSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityTrackedRefSelectorImpl::new,
                GitLabSecurityTrackedRefSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        true,
                        true,
                        "x",
                        GitLabSecurityTrackedRefType.BRANCH,
                        GitLabSecurityTrackedRefState.TRACKED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1);
    }
}

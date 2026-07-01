import { useEffect, useRef } from 'react';

export type SnackbarProps = {
  open: boolean;
  type: 'success' | 'error';
  message: string;
};

export const Snackbar = (props: SnackbarProps) => {
  const { open, type, message } = props;
  const popoverRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    const popoverElem = popoverRef.current;
    if (popoverElem === null) return;

    if (open) {
      if (!popoverElem.matches(':popover-open')) popoverElem.showPopover();
    } else {
      if (popoverElem.matches(':popover-open')) popoverElem.hidePopover();
    }
  }, [open]);

  return (
    <div popover="manual" ref={popoverRef} className={`snackbar ${type}`}>
      <span>{message}</span>
    </div>
  );
};
